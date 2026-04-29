package com.github.mahmudindev.mcmod.largebiomesdimension;

import com.github.mahmudindev.mcmod.largebiomesdimension.platform.Services;
import com.github.mahmudindev.mcmod.largebiomesdimension.platform.services.IPlatformHelper;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;

public final class LargeBiomesDimension {
    public static final String MOD_ID = "largebiomesdimension";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static final IPlatformHelper PLATFORM = Services.PLATFORM;

    public static void init() {
        // Write common init code here.
    }
}
