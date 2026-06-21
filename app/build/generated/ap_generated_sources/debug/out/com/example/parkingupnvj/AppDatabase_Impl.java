package com.example.parkingupnvj;

import androidx.annotation.NonNull;
import androidx.room.DatabaseConfiguration;
import androidx.room.InvalidationTracker;
import androidx.room.RoomDatabase;
import androidx.room.RoomOpenHelper;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.sqlite.db.SupportSQLiteOpenHelper;
import java.lang.Class;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@SuppressWarnings({"unchecked", "deprecation"})
public final class AppDatabase_Impl extends AppDatabase {
  private volatile ParkingDao _parkingDao;

  @Override
  @NonNull
  protected SupportSQLiteOpenHelper createOpenHelper(@NonNull final DatabaseConfiguration config) {
    final SupportSQLiteOpenHelper.Callback _openCallback = new RoomOpenHelper(config, new RoomOpenHelper.Delegate(4) {
      @Override
      public void createAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS `lahan_parkir` (`id` TEXT NOT NULL, `nama` TEXT, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS `unit_lahan_parkir` (`id` TEXT NOT NULL, `lahan_induk` TEXT NOT NULL, `nama` TEXT, `is_used` INTEGER NOT NULL, PRIMARY KEY(`id`), FOREIGN KEY(`lahan_induk`) REFERENCES `lahan_parkir`(`id`) ON UPDATE NO ACTION ON DELETE CASCADE )");
        db.execSQL("CREATE TABLE IF NOT EXISTS `transaksi` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `tipe_kendaraan` TEXT, `identitas_kendaraan` TEXT, `waktu_masuk` INTEGER NOT NULL, `durasi_menit` INTEGER NOT NULL, `jumlah_dibayarkan` INTEGER NOT NULL, `alat_pembayaran` TEXT, `is_paid` INTEGER NOT NULL, `slotId` TEXT, `lahanId` TEXT, `gateLocation` TEXT, `is_completed` INTEGER NOT NULL, PRIMARY KEY(`id`))");
        db.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        db.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cfa1d99f26931fee88e22050b69110e9')");
      }

      @Override
      public void dropAllTables(@NonNull final SupportSQLiteDatabase db) {
        db.execSQL("DROP TABLE IF EXISTS `lahan_parkir`");
        db.execSQL("DROP TABLE IF EXISTS `unit_lahan_parkir`");
        db.execSQL("DROP TABLE IF EXISTS `transaksi`");
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onDestructiveMigration(db);
          }
        }
      }

      @Override
      public void onCreate(@NonNull final SupportSQLiteDatabase db) {
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onCreate(db);
          }
        }
      }

      @Override
      public void onOpen(@NonNull final SupportSQLiteDatabase db) {
        mDatabase = db;
        db.execSQL("PRAGMA foreign_keys = ON");
        internalInitInvalidationTracker(db);
        final List<? extends RoomDatabase.Callback> _callbacks = mCallbacks;
        if (_callbacks != null) {
          for (RoomDatabase.Callback _callback : _callbacks) {
            _callback.onOpen(db);
          }
        }
      }

      @Override
      public void onPreMigrate(@NonNull final SupportSQLiteDatabase db) {
        DBUtil.dropFtsSyncTriggers(db);
      }

      @Override
      public void onPostMigrate(@NonNull final SupportSQLiteDatabase db) {
      }

      @Override
      @NonNull
      public RoomOpenHelper.ValidationResult onValidateSchema(
          @NonNull final SupportSQLiteDatabase db) {
        final HashMap<String, TableInfo.Column> _columnsLahanParkir = new HashMap<String, TableInfo.Column>(2);
        _columnsLahanParkir.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsLahanParkir.put("nama", new TableInfo.Column("nama", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysLahanParkir = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesLahanParkir = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoLahanParkir = new TableInfo("lahan_parkir", _columnsLahanParkir, _foreignKeysLahanParkir, _indicesLahanParkir);
        final TableInfo _existingLahanParkir = TableInfo.read(db, "lahan_parkir");
        if (!_infoLahanParkir.equals(_existingLahanParkir)) {
          return new RoomOpenHelper.ValidationResult(false, "lahan_parkir(com.example.parkingupnvj.LahanParkir).\n"
                  + " Expected:\n" + _infoLahanParkir + "\n"
                  + " Found:\n" + _existingLahanParkir);
        }
        final HashMap<String, TableInfo.Column> _columnsUnitLahanParkir = new HashMap<String, TableInfo.Column>(4);
        _columnsUnitLahanParkir.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUnitLahanParkir.put("lahan_induk", new TableInfo.Column("lahan_induk", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUnitLahanParkir.put("nama", new TableInfo.Column("nama", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsUnitLahanParkir.put("is_used", new TableInfo.Column("is_used", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysUnitLahanParkir = new HashSet<TableInfo.ForeignKey>(1);
        _foreignKeysUnitLahanParkir.add(new TableInfo.ForeignKey("lahan_parkir", "CASCADE", "NO ACTION", Arrays.asList("lahan_induk"), Arrays.asList("id")));
        final HashSet<TableInfo.Index> _indicesUnitLahanParkir = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoUnitLahanParkir = new TableInfo("unit_lahan_parkir", _columnsUnitLahanParkir, _foreignKeysUnitLahanParkir, _indicesUnitLahanParkir);
        final TableInfo _existingUnitLahanParkir = TableInfo.read(db, "unit_lahan_parkir");
        if (!_infoUnitLahanParkir.equals(_existingUnitLahanParkir)) {
          return new RoomOpenHelper.ValidationResult(false, "unit_lahan_parkir(com.example.parkingupnvj.UnitLahanParkir).\n"
                  + " Expected:\n" + _infoUnitLahanParkir + "\n"
                  + " Found:\n" + _existingUnitLahanParkir);
        }
        final HashMap<String, TableInfo.Column> _columnsTransaksi = new HashMap<String, TableInfo.Column>(13);
        _columnsTransaksi.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("tipe_kendaraan", new TableInfo.Column("tipe_kendaraan", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("identitas_kendaraan", new TableInfo.Column("identitas_kendaraan", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("waktu_masuk", new TableInfo.Column("waktu_masuk", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("durasi_menit", new TableInfo.Column("durasi_menit", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("jumlah_dibayarkan", new TableInfo.Column("jumlah_dibayarkan", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("alat_pembayaran", new TableInfo.Column("alat_pembayaran", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("is_paid", new TableInfo.Column("is_paid", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("slotId", new TableInfo.Column("slotId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("lahanId", new TableInfo.Column("lahanId", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("gateLocation", new TableInfo.Column("gateLocation", "TEXT", false, 0, null, TableInfo.CREATED_FROM_ENTITY));
        _columnsTransaksi.put("is_completed", new TableInfo.Column("is_completed", "INTEGER", true, 0, null, TableInfo.CREATED_FROM_ENTITY));
        final HashSet<TableInfo.ForeignKey> _foreignKeysTransaksi = new HashSet<TableInfo.ForeignKey>(0);
        final HashSet<TableInfo.Index> _indicesTransaksi = new HashSet<TableInfo.Index>(0);
        final TableInfo _infoTransaksi = new TableInfo("transaksi", _columnsTransaksi, _foreignKeysTransaksi, _indicesTransaksi);
        final TableInfo _existingTransaksi = TableInfo.read(db, "transaksi");
        if (!_infoTransaksi.equals(_existingTransaksi)) {
          return new RoomOpenHelper.ValidationResult(false, "transaksi(com.example.parkingupnvj.Transaksi).\n"
                  + " Expected:\n" + _infoTransaksi + "\n"
                  + " Found:\n" + _existingTransaksi);
        }
        return new RoomOpenHelper.ValidationResult(true, null);
      }
    }, "cfa1d99f26931fee88e22050b69110e9", "298c3b8fa44a29d3c321e7a23ad6edbb");
    final SupportSQLiteOpenHelper.Configuration _sqliteConfig = SupportSQLiteOpenHelper.Configuration.builder(config.context).name(config.name).callback(_openCallback).build();
    final SupportSQLiteOpenHelper _helper = config.sqliteOpenHelperFactory.create(_sqliteConfig);
    return _helper;
  }

  @Override
  @NonNull
  protected InvalidationTracker createInvalidationTracker() {
    final HashMap<String, String> _shadowTablesMap = new HashMap<String, String>(0);
    final HashMap<String, Set<String>> _viewTables = new HashMap<String, Set<String>>(0);
    return new InvalidationTracker(this, _shadowTablesMap, _viewTables, "lahan_parkir","unit_lahan_parkir","transaksi");
  }

  @Override
  public void clearAllTables() {
    super.assertNotMainThread();
    final SupportSQLiteDatabase _db = super.getOpenHelper().getWritableDatabase();
    final boolean _supportsDeferForeignKeys = android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.LOLLIPOP;
    try {
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = FALSE");
      }
      super.beginTransaction();
      if (_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA defer_foreign_keys = TRUE");
      }
      _db.execSQL("DELETE FROM `lahan_parkir`");
      _db.execSQL("DELETE FROM `unit_lahan_parkir`");
      _db.execSQL("DELETE FROM `transaksi`");
      super.setTransactionSuccessful();
    } finally {
      super.endTransaction();
      if (!_supportsDeferForeignKeys) {
        _db.execSQL("PRAGMA foreign_keys = TRUE");
      }
      _db.query("PRAGMA wal_checkpoint(FULL)").close();
      if (!_db.inTransaction()) {
        _db.execSQL("VACUUM");
      }
    }
  }

  @Override
  @NonNull
  protected Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
    final HashMap<Class<?>, List<Class<?>>> _typeConvertersMap = new HashMap<Class<?>, List<Class<?>>>();
    _typeConvertersMap.put(ParkingDao.class, ParkingDao_Impl.getRequiredConverters());
    return _typeConvertersMap;
  }

  @Override
  @NonNull
  public Set<Class<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecs() {
    final HashSet<Class<? extends AutoMigrationSpec>> _autoMigrationSpecsSet = new HashSet<Class<? extends AutoMigrationSpec>>();
    return _autoMigrationSpecsSet;
  }

  @Override
  @NonNull
  public List<Migration> getAutoMigrations(
      @NonNull final Map<Class<? extends AutoMigrationSpec>, AutoMigrationSpec> autoMigrationSpecs) {
    final List<Migration> _autoMigrations = new ArrayList<Migration>();
    return _autoMigrations;
  }

  @Override
  public ParkingDao parkingDao() {
    if (_parkingDao != null) {
      return _parkingDao;
    } else {
      synchronized(this) {
        if(_parkingDao == null) {
          _parkingDao = new ParkingDao_Impl(this);
        }
        return _parkingDao;
      }
    }
  }
}
