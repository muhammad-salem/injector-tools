package org.injector.tools.utils;

import lombok.extern.slf4j.Slf4j;
import org.injector.tools.config.utils.ManageConfig;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

@Slf4j
public class R {


    public static String separator = File.separator;
    public static String app_name = "injector-tools";
    public static String UserHome = System.getProperty("user.home");


    public static String ConfigPath = UserHome + separator
            + ".config" + separator + app_name;
    //	public static String PolipoApp = ConfigPath + separator + "polipo";
    public static String StaticPoint = ConfigPath + separator + "static.json";
    public static String ConfigJsonFile = ConfigPath + separator + "config.json";
    public static String PolipoConfigFile = ConfigPath + separator + "polipo.prop";
    public static String CachePath = UserHome + separator
            + ".cache" + separator + app_name;
    public static String LockFile = CachePath + separator + "lock";
    public static String PolipoCache = CachePath + separator + "polipo" + separator;
    public static String TempDir = "/tmp/";

    static {
        String cacheFolder = "";
        if (PlatformUtil.isWin7OrLater()) {
            cacheFolder = UserHome + separator + "AppData"
                    + separator + "Roaming" + separator + app_name + separator;
            CachePath = cacheFolder + "cache";
            ConfigPath = cacheFolder + "config";

        } else if (PlatformUtil.isWindows()) {

            cacheFolder = UserHome + separator + "Application Data"
                    + separator + app_name + separator;
            CachePath = cacheFolder + "cache";
            ConfigPath = cacheFolder + "config";

        } else if (PlatformUtil.isMac()) { // Library/Application Support/
            cacheFolder = UserHome + separator + "Library" + separator + "Application Support"
                    + separator + app_name + separator;

            CachePath = cacheFolder + "cache";
            ConfigPath = cacheFolder + "config";
            TempDir = UserHome + "/Library/Caches/TemporaryItems/";
        }

        LockFile = CachePath + separator + "lock";
    }

    /* ========================================================================= */
    /* ========================== Resources Methods Init ======================= */
    public static void InitDirs() {

        File creator = new File(ConfigPath);
        mkdir(creator);
        creator = new File(CachePath);
        mkdir(creator);
        creator = new File(PolipoCache);
        mkdir(creator);
    }

    private static void mkdir(File creator) {
        try {
            Files.createDirectory(creator.toPath());
        } catch (Exception e) {
            if (e instanceof IOException) {
                System.err.println("Can't make hidden");
            } else {
                System.err.println("Can't create directory");
            }
        }
    }

    /* ========================================================================= */
    /* ======================== Resources Methods onSave ======================= */

    public static void writeConfigFiles() {
        Utils.toJsonFile(StaticPoint, ConfigJsonFile);
        ManageConfig.writeConfig(ConfigJsonFile);
    }

    public static void Save_Changes_Progress() {
        writeConfigFiles();
    }

    public static void INIT_CHANGES() {
        InitDirs();
    }

}
