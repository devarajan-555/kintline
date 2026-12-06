// SPDX-License-Identifier: Apache-2.0
// Copyright 2026 Poelys

package com.poelys.kintline.engine;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Engine log. stdout is redirected to /data/local/tmp/kintline-engine.log by the start script. */
final class Log {
    private static final SimpleDateFormat FMT = new SimpleDateFormat("HH:mm:ss.SSS", Locale.US);

    private Log() {}

    static synchronized void i(String msg) {
        System.out.println(FMT.format(new Date()) + "  " + msg);
        System.out.flush();
    }

    static void w(String msg) {
        i("WARN " + msg);
    }

    static void e(String msg, Throwable t) {
        i("ERROR " + msg + ": " + t);
        t.printStackTrace(System.out);
        System.out.flush();
    }
}
