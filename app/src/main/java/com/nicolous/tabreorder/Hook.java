package com.nicolous.tabreorder;

import org.luckypray.dexkit.DexKitBridge;
import org.luckypray.dexkit.query.FindMethod;
import org.luckypray.dexkit.query.matchers.MethodMatcher;
import org.luckypray.dexkit.result.MethodData;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage.LoadPackageParam;

public class Hook implements IXposedHookLoadPackage {
    // Left to right. 200 = Chats, 300 = Updates, 400 = Calls.
    // Any other tab (e.g. You) stays after these, in its original order.
    private static final List<Integer> ORDER = Arrays.asList(200, 300, 400);
    private static final String TAG = "TabReorder: ";

    @Override
    public void handleLoadPackage(LoadPackageParam lp) {
        if (!lp.packageName.equals("com.whatsapp") && !lp.packageName.equals("com.whatsapp.w4b")) return;
        if (!lp.processName.equals(lp.packageName)) return;
        try {
            System.loadLibrary("dexkit");
            try (DexKitBridge bridge = DexKitBridge.create(lp.appInfo.sourceDir)) {
                List<MethodData> found = new ArrayList<>(bridge.findMethod(FindMethod.create().matcher(
                        MethodMatcher.create()
                                .addUsingNumber(200)
                                .addUsingNumber(300)
                                .returnType(ArrayList.class))));
                if (found.size() != 1) {
                    XposedBridge.log(TAG + "expected 1 tab list method, found " + found.size());
                    return;
                }
                Method method = found.get(0).getMethodInstance(lp.classLoader);
                XposedBridge.hookMethod(method, new XC_MethodHook() {
                    @Override
                    @SuppressWarnings("unchecked")
                    protected void afterHookedMethod(MethodHookParam param) {
                        ArrayList<Integer> tabs = (ArrayList<Integer>) param.getResult();
                        if (tabs == null) return;
                        String before = tabs.toString();
                        // Sort in place so every holder of this list sees one order. Sort is stable.
                        Collections.sort(tabs, (a, b) -> Integer.compare(rank(a), rank(b)));
                        XposedBridge.log(TAG + before + " -> " + tabs);
                    }
                });
                XposedBridge.log(TAG + "hooked " + method);
            }
        } catch (Throwable t) {
            XposedBridge.log(TAG + "failed");
            XposedBridge.log(t);
        }
    }

    private static int rank(Integer id) {
        int i = ORDER.indexOf(id);
        return i < 0 ? ORDER.size() : i;
    }
}
