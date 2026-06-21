package com.example.parkingupnvj;

import android.database.Cursor;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;

@SuppressWarnings({"unchecked", "deprecation"})
public final class ParkingDao_Impl implements ParkingDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<LahanParkir> __insertionAdapterOfLahanParkir;

  private final EntityInsertionAdapter<UnitLahanParkir> __insertionAdapterOfUnitLahanParkir;

  private final EntityInsertionAdapter<Transaksi> __insertionAdapterOfTransaksi;

  private final EntityDeletionOrUpdateAdapter<UnitLahanParkir> __updateAdapterOfUnitLahanParkir;

  private final EntityDeletionOrUpdateAdapter<Transaksi> __updateAdapterOfTransaksi;

  public ParkingDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfLahanParkir = new EntityInsertionAdapter<LahanParkir>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `lahan_parkir` (`id`,`nama`) VALUES (?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final LahanParkir entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.nama == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.nama);
        }
      }
    };
    this.__insertionAdapterOfUnitLahanParkir = new EntityInsertionAdapter<UnitLahanParkir>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `unit_lahan_parkir` (`id`,`lahan_induk`,`nama`,`is_used`) VALUES (?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final UnitLahanParkir entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.lahan_induk == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.lahan_induk);
        }
        if (entity.nama == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.nama);
        }
        final int _tmp = entity.is_used ? 1 : 0;
        statement.bindLong(4, _tmp);
      }
    };
    this.__insertionAdapterOfTransaksi = new EntityInsertionAdapter<Transaksi>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR ABORT INTO `transaksi` (`id`,`userId`,`tipe_kendaraan`,`identitas_kendaraan`,`waktu_masuk`,`durasi_menit`,`jumlah_dibayarkan`,`alat_pembayaran`,`is_paid`,`slotId`,`lahanId`,`gateLocation`,`is_completed`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Transaksi entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.tipe_kendaraan == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.tipe_kendaraan);
        }
        if (entity.identitas_kendaraan == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.identitas_kendaraan);
        }
        statement.bindLong(5, entity.waktu_masuk);
        statement.bindLong(6, entity.durasi_menit);
        statement.bindLong(7, entity.jumlah_dibayarkan);
        if (entity.alat_pembayaran == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.alat_pembayaran);
        }
        final int _tmp = entity.is_paid ? 1 : 0;
        statement.bindLong(9, _tmp);
        if (entity.slotId == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.slotId);
        }
        if (entity.lahanId == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.lahanId);
        }
        if (entity.gateLocation == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.gateLocation);
        }
        final int _tmp_1 = entity.is_completed ? 1 : 0;
        statement.bindLong(13, _tmp_1);
      }
    };
    this.__updateAdapterOfUnitLahanParkir = new EntityDeletionOrUpdateAdapter<UnitLahanParkir>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `unit_lahan_parkir` SET `id` = ?,`lahan_induk` = ?,`nama` = ?,`is_used` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          final UnitLahanParkir entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.lahan_induk == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.lahan_induk);
        }
        if (entity.nama == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.nama);
        }
        final int _tmp = entity.is_used ? 1 : 0;
        statement.bindLong(4, _tmp);
        if (entity.id == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.id);
        }
      }
    };
    this.__updateAdapterOfTransaksi = new EntityDeletionOrUpdateAdapter<Transaksi>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `transaksi` SET `id` = ?,`userId` = ?,`tipe_kendaraan` = ?,`identitas_kendaraan` = ?,`waktu_masuk` = ?,`durasi_menit` = ?,`jumlah_dibayarkan` = ?,`alat_pembayaran` = ?,`is_paid` = ?,`slotId` = ?,`lahanId` = ?,`gateLocation` = ?,`is_completed` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement, final Transaksi entity) {
        if (entity.id == null) {
          statement.bindNull(1);
        } else {
          statement.bindString(1, entity.id);
        }
        if (entity.userId == null) {
          statement.bindNull(2);
        } else {
          statement.bindString(2, entity.userId);
        }
        if (entity.tipe_kendaraan == null) {
          statement.bindNull(3);
        } else {
          statement.bindString(3, entity.tipe_kendaraan);
        }
        if (entity.identitas_kendaraan == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.identitas_kendaraan);
        }
        statement.bindLong(5, entity.waktu_masuk);
        statement.bindLong(6, entity.durasi_menit);
        statement.bindLong(7, entity.jumlah_dibayarkan);
        if (entity.alat_pembayaran == null) {
          statement.bindNull(8);
        } else {
          statement.bindString(8, entity.alat_pembayaran);
        }
        final int _tmp = entity.is_paid ? 1 : 0;
        statement.bindLong(9, _tmp);
        if (entity.slotId == null) {
          statement.bindNull(10);
        } else {
          statement.bindString(10, entity.slotId);
        }
        if (entity.lahanId == null) {
          statement.bindNull(11);
        } else {
          statement.bindString(11, entity.lahanId);
        }
        if (entity.gateLocation == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.gateLocation);
        }
        final int _tmp_1 = entity.is_completed ? 1 : 0;
        statement.bindLong(13, _tmp_1);
        if (entity.id == null) {
          statement.bindNull(14);
        } else {
          statement.bindString(14, entity.id);
        }
      }
    };
  }

  @Override
  public void insertLahan(final LahanParkir lahan) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfLahanParkir.insert(lahan);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertUnit(final UnitLahanParkir unit) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfUnitLahanParkir.insert(unit);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void insertTransaksi(final Transaksi transaksi) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __insertionAdapterOfTransaksi.insert(transaksi);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateUnit(final UnitLahanParkir unit) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfUnitLahanParkir.handle(unit);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public void updateTransaksi(final Transaksi transaksi) {
    __db.assertNotSuspendingTransaction();
    __db.beginTransaction();
    try {
      __updateAdapterOfTransaksi.handle(transaksi);
      __db.setTransactionSuccessful();
    } finally {
      __db.endTransaction();
    }
  }

  @Override
  public List<LahanParkir> getAllLahan() {
    final String _sql = "SELECT * FROM lahan_parkir";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final List<LahanParkir> _result = new ArrayList<LahanParkir>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final LahanParkir _item;
        _item = new LahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _item.id = null;
        } else {
          _item.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _item.nama = null;
        } else {
          _item.nama = _cursor.getString(_cursorIndexOfNama);
        }
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LahanParkir getLahanByName(final String name) {
    final String _sql = "SELECT * FROM lahan_parkir WHERE nama = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final LahanParkir _result;
      if (_cursor.moveToFirst()) {
        _result = new LahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _result.nama = null;
        } else {
          _result.nama = _cursor.getString(_cursorIndexOfNama);
        }
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<LahanParkir> getLahanByNameLiveData(final String name) {
    final String _sql = "SELECT * FROM lahan_parkir WHERE nama = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"lahan_parkir"}, false, new Callable<LahanParkir>() {
      @Override
      @Nullable
      public LahanParkir call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
          final LahanParkir _result;
          if (_cursor.moveToFirst()) {
            _result = new LahanParkir();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _result.id = null;
            } else {
              _result.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfNama)) {
              _result.nama = null;
            } else {
              _result.nama = _cursor.getString(_cursorIndexOfNama);
            }
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<List<UnitLahanParkir>> getUnitsByLahan(final String lahanId) {
    final String _sql = "SELECT * FROM unit_lahan_parkir WHERE lahan_induk = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"unit_lahan_parkir"}, false, new Callable<List<UnitLahanParkir>>() {
      @Override
      @Nullable
      public List<UnitLahanParkir> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
          final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
          final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
          final List<UnitLahanParkir> _result = new ArrayList<UnitLahanParkir>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final UnitLahanParkir _item;
            _item = new UnitLahanParkir();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _item.id = null;
            } else {
              _item.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
              _item.lahan_induk = null;
            } else {
              _item.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
            }
            if (_cursor.isNull(_cursorIndexOfNama)) {
              _item.nama = null;
            } else {
              _item.nama = _cursor.getString(_cursorIndexOfNama);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
            _item.is_used = _tmp != 0;
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public List<UnitLahanParkir> getUnitsByLahanSync(final String lahanId) {
    final String _sql = "SELECT * FROM unit_lahan_parkir WHERE lahan_induk = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
      final List<UnitLahanParkir> _result = new ArrayList<UnitLahanParkir>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final UnitLahanParkir _item;
        _item = new UnitLahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _item.id = null;
        } else {
          _item.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
          _item.lahan_induk = null;
        } else {
          _item.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _item.nama = null;
        } else {
          _item.nama = _cursor.getString(_cursorIndexOfNama);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
        _item.is_used = _tmp != 0;
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Integer> getAvailableCount(final String lahanId) {
    final String _sql = "SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = ? AND is_used = 0";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"unit_lahan_parkir"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public LiveData<Integer> getTotalCountLiveData(final String lahanId) {
    final String _sql = "SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    return __db.getInvalidationTracker().createLiveData(new String[] {"unit_lahan_parkir"}, false, new Callable<Integer>() {
      @Override
      @Nullable
      public Integer call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final Integer _result;
          if (_cursor.moveToFirst()) {
            final Integer _tmp;
            if (_cursor.isNull(0)) {
              _tmp = null;
            } else {
              _tmp = _cursor.getInt(0);
            }
            _result = _tmp;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public int getTotalCount(final String lahanId) {
    final String _sql = "SELECT COUNT(*) FROM unit_lahan_parkir WHERE lahan_induk = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _result;
      if (_cursor.moveToFirst()) {
        _result = _cursor.getInt(0);
      } else {
        _result = 0;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<UnitLahanParkir> getAllUnitsManual() {
    final String _sql = "SELECT * FROM unit_lahan_parkir";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
      final List<UnitLahanParkir> _result = new ArrayList<UnitLahanParkir>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final UnitLahanParkir _item;
        _item = new UnitLahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _item.id = null;
        } else {
          _item.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
          _item.lahan_induk = null;
        } else {
          _item.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _item.nama = null;
        } else {
          _item.nama = _cursor.getString(_cursorIndexOfNama);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
        _item.is_used = _tmp != 0;
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public UnitLahanParkir getUnitById(final String unitId) {
    final String _sql = "SELECT * FROM unit_lahan_parkir WHERE id = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (unitId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, unitId);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
      final UnitLahanParkir _result;
      if (_cursor.moveToFirst()) {
        _result = new UnitLahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
          _result.lahan_induk = null;
        } else {
          _result.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _result.nama = null;
        } else {
          _result.nama = _cursor.getString(_cursorIndexOfNama);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
        _result.is_used = _tmp != 0;
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public UnitLahanParkir getUnitByName(final String name) {
    final String _sql = "SELECT * FROM unit_lahan_parkir WHERE nama = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
      final UnitLahanParkir _result;
      if (_cursor.moveToFirst()) {
        _result = new UnitLahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
          _result.lahan_induk = null;
        } else {
          _result.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _result.nama = null;
        } else {
          _result.nama = _cursor.getString(_cursorIndexOfNama);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
        _result.is_used = _tmp != 0;
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public UnitLahanParkir getUnitByLahanAndName(final String lahanId, final String name) {
    final String _sql = "SELECT * FROM unit_lahan_parkir WHERE lahan_induk = ? AND nama = ? LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    if (lahanId == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, lahanId);
    }
    _argIndex = 2;
    if (name == null) {
      _statement.bindNull(_argIndex);
    } else {
      _statement.bindString(_argIndex, name);
    }
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfLahanInduk = CursorUtil.getColumnIndexOrThrow(_cursor, "lahan_induk");
      final int _cursorIndexOfNama = CursorUtil.getColumnIndexOrThrow(_cursor, "nama");
      final int _cursorIndexOfIsUsed = CursorUtil.getColumnIndexOrThrow(_cursor, "is_used");
      final UnitLahanParkir _result;
      if (_cursor.moveToFirst()) {
        _result = new UnitLahanParkir();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanInduk)) {
          _result.lahan_induk = null;
        } else {
          _result.lahan_induk = _cursor.getString(_cursorIndexOfLahanInduk);
        }
        if (_cursor.isNull(_cursorIndexOfNama)) {
          _result.nama = null;
        } else {
          _result.nama = _cursor.getString(_cursorIndexOfNama);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsUsed);
        _result.is_used = _tmp != 0;
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public List<Transaksi> getAllTransaksi() {
    final String _sql = "SELECT * FROM transaksi ORDER BY waktu_masuk DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfTipeKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "tipe_kendaraan");
      final int _cursorIndexOfIdentitasKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "identitas_kendaraan");
      final int _cursorIndexOfWaktuMasuk = CursorUtil.getColumnIndexOrThrow(_cursor, "waktu_masuk");
      final int _cursorIndexOfDurasiMenit = CursorUtil.getColumnIndexOrThrow(_cursor, "durasi_menit");
      final int _cursorIndexOfJumlahDibayarkan = CursorUtil.getColumnIndexOrThrow(_cursor, "jumlah_dibayarkan");
      final int _cursorIndexOfAlatPembayaran = CursorUtil.getColumnIndexOrThrow(_cursor, "alat_pembayaran");
      final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "is_paid");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfLahanId = CursorUtil.getColumnIndexOrThrow(_cursor, "lahanId");
      final int _cursorIndexOfGateLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "gateLocation");
      final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
      final List<Transaksi> _result = new ArrayList<Transaksi>(_cursor.getCount());
      while (_cursor.moveToNext()) {
        final Transaksi _item;
        _item = new Transaksi();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _item.id = null;
        } else {
          _item.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _item.userId = null;
        } else {
          _item.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfTipeKendaraan)) {
          _item.tipe_kendaraan = null;
        } else {
          _item.tipe_kendaraan = _cursor.getString(_cursorIndexOfTipeKendaraan);
        }
        if (_cursor.isNull(_cursorIndexOfIdentitasKendaraan)) {
          _item.identitas_kendaraan = null;
        } else {
          _item.identitas_kendaraan = _cursor.getString(_cursorIndexOfIdentitasKendaraan);
        }
        _item.waktu_masuk = _cursor.getLong(_cursorIndexOfWaktuMasuk);
        _item.durasi_menit = _cursor.getInt(_cursorIndexOfDurasiMenit);
        _item.jumlah_dibayarkan = _cursor.getInt(_cursorIndexOfJumlahDibayarkan);
        if (_cursor.isNull(_cursorIndexOfAlatPembayaran)) {
          _item.alat_pembayaran = null;
        } else {
          _item.alat_pembayaran = _cursor.getString(_cursorIndexOfAlatPembayaran);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
        _item.is_paid = _tmp != 0;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _item.slotId = null;
        } else {
          _item.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanId)) {
          _item.lahanId = null;
        } else {
          _item.lahanId = _cursor.getString(_cursorIndexOfLahanId);
        }
        if (_cursor.isNull(_cursorIndexOfGateLocation)) {
          _item.gateLocation = null;
        } else {
          _item.gateLocation = _cursor.getString(_cursorIndexOfGateLocation);
        }
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
        _item.is_completed = _tmp_1 != 0;
        _result.add(_item);
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @Override
  public LiveData<Transaksi> getLatestActiveTransaction() {
    final String _sql = "SELECT * FROM transaksi WHERE is_paid = 1 AND is_completed = 0 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return __db.getInvalidationTracker().createLiveData(new String[] {"transaksi"}, false, new Callable<Transaksi>() {
      @Override
      @Nullable
      public Transaksi call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
          final int _cursorIndexOfTipeKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "tipe_kendaraan");
          final int _cursorIndexOfIdentitasKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "identitas_kendaraan");
          final int _cursorIndexOfWaktuMasuk = CursorUtil.getColumnIndexOrThrow(_cursor, "waktu_masuk");
          final int _cursorIndexOfDurasiMenit = CursorUtil.getColumnIndexOrThrow(_cursor, "durasi_menit");
          final int _cursorIndexOfJumlahDibayarkan = CursorUtil.getColumnIndexOrThrow(_cursor, "jumlah_dibayarkan");
          final int _cursorIndexOfAlatPembayaran = CursorUtil.getColumnIndexOrThrow(_cursor, "alat_pembayaran");
          final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "is_paid");
          final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
          final int _cursorIndexOfLahanId = CursorUtil.getColumnIndexOrThrow(_cursor, "lahanId");
          final int _cursorIndexOfGateLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "gateLocation");
          final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
          final Transaksi _result;
          if (_cursor.moveToFirst()) {
            _result = new Transaksi();
            if (_cursor.isNull(_cursorIndexOfId)) {
              _result.id = null;
            } else {
              _result.id = _cursor.getString(_cursorIndexOfId);
            }
            if (_cursor.isNull(_cursorIndexOfUserId)) {
              _result.userId = null;
            } else {
              _result.userId = _cursor.getString(_cursorIndexOfUserId);
            }
            if (_cursor.isNull(_cursorIndexOfTipeKendaraan)) {
              _result.tipe_kendaraan = null;
            } else {
              _result.tipe_kendaraan = _cursor.getString(_cursorIndexOfTipeKendaraan);
            }
            if (_cursor.isNull(_cursorIndexOfIdentitasKendaraan)) {
              _result.identitas_kendaraan = null;
            } else {
              _result.identitas_kendaraan = _cursor.getString(_cursorIndexOfIdentitasKendaraan);
            }
            _result.waktu_masuk = _cursor.getLong(_cursorIndexOfWaktuMasuk);
            _result.durasi_menit = _cursor.getInt(_cursorIndexOfDurasiMenit);
            _result.jumlah_dibayarkan = _cursor.getInt(_cursorIndexOfJumlahDibayarkan);
            if (_cursor.isNull(_cursorIndexOfAlatPembayaran)) {
              _result.alat_pembayaran = null;
            } else {
              _result.alat_pembayaran = _cursor.getString(_cursorIndexOfAlatPembayaran);
            }
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
            _result.is_paid = _tmp != 0;
            if (_cursor.isNull(_cursorIndexOfSlotId)) {
              _result.slotId = null;
            } else {
              _result.slotId = _cursor.getString(_cursorIndexOfSlotId);
            }
            if (_cursor.isNull(_cursorIndexOfLahanId)) {
              _result.lahanId = null;
            } else {
              _result.lahanId = _cursor.getString(_cursorIndexOfLahanId);
            }
            if (_cursor.isNull(_cursorIndexOfGateLocation)) {
              _result.gateLocation = null;
            } else {
              _result.gateLocation = _cursor.getString(_cursorIndexOfGateLocation);
            }
            final int _tmp_1;
            _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
            _result.is_completed = _tmp_1 != 0;
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Transaksi getLatestActiveTransactionSync() {
    final String _sql = "SELECT * FROM transaksi WHERE is_paid = 1 AND is_completed = 0 LIMIT 1";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    __db.assertNotSuspendingTransaction();
    final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
    try {
      final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
      final int _cursorIndexOfUserId = CursorUtil.getColumnIndexOrThrow(_cursor, "userId");
      final int _cursorIndexOfTipeKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "tipe_kendaraan");
      final int _cursorIndexOfIdentitasKendaraan = CursorUtil.getColumnIndexOrThrow(_cursor, "identitas_kendaraan");
      final int _cursorIndexOfWaktuMasuk = CursorUtil.getColumnIndexOrThrow(_cursor, "waktu_masuk");
      final int _cursorIndexOfDurasiMenit = CursorUtil.getColumnIndexOrThrow(_cursor, "durasi_menit");
      final int _cursorIndexOfJumlahDibayarkan = CursorUtil.getColumnIndexOrThrow(_cursor, "jumlah_dibayarkan");
      final int _cursorIndexOfAlatPembayaran = CursorUtil.getColumnIndexOrThrow(_cursor, "alat_pembayaran");
      final int _cursorIndexOfIsPaid = CursorUtil.getColumnIndexOrThrow(_cursor, "is_paid");
      final int _cursorIndexOfSlotId = CursorUtil.getColumnIndexOrThrow(_cursor, "slotId");
      final int _cursorIndexOfLahanId = CursorUtil.getColumnIndexOrThrow(_cursor, "lahanId");
      final int _cursorIndexOfGateLocation = CursorUtil.getColumnIndexOrThrow(_cursor, "gateLocation");
      final int _cursorIndexOfIsCompleted = CursorUtil.getColumnIndexOrThrow(_cursor, "is_completed");
      final Transaksi _result;
      if (_cursor.moveToFirst()) {
        _result = new Transaksi();
        if (_cursor.isNull(_cursorIndexOfId)) {
          _result.id = null;
        } else {
          _result.id = _cursor.getString(_cursorIndexOfId);
        }
        if (_cursor.isNull(_cursorIndexOfUserId)) {
          _result.userId = null;
        } else {
          _result.userId = _cursor.getString(_cursorIndexOfUserId);
        }
        if (_cursor.isNull(_cursorIndexOfTipeKendaraan)) {
          _result.tipe_kendaraan = null;
        } else {
          _result.tipe_kendaraan = _cursor.getString(_cursorIndexOfTipeKendaraan);
        }
        if (_cursor.isNull(_cursorIndexOfIdentitasKendaraan)) {
          _result.identitas_kendaraan = null;
        } else {
          _result.identitas_kendaraan = _cursor.getString(_cursorIndexOfIdentitasKendaraan);
        }
        _result.waktu_masuk = _cursor.getLong(_cursorIndexOfWaktuMasuk);
        _result.durasi_menit = _cursor.getInt(_cursorIndexOfDurasiMenit);
        _result.jumlah_dibayarkan = _cursor.getInt(_cursorIndexOfJumlahDibayarkan);
        if (_cursor.isNull(_cursorIndexOfAlatPembayaran)) {
          _result.alat_pembayaran = null;
        } else {
          _result.alat_pembayaran = _cursor.getString(_cursorIndexOfAlatPembayaran);
        }
        final int _tmp;
        _tmp = _cursor.getInt(_cursorIndexOfIsPaid);
        _result.is_paid = _tmp != 0;
        if (_cursor.isNull(_cursorIndexOfSlotId)) {
          _result.slotId = null;
        } else {
          _result.slotId = _cursor.getString(_cursorIndexOfSlotId);
        }
        if (_cursor.isNull(_cursorIndexOfLahanId)) {
          _result.lahanId = null;
        } else {
          _result.lahanId = _cursor.getString(_cursorIndexOfLahanId);
        }
        if (_cursor.isNull(_cursorIndexOfGateLocation)) {
          _result.gateLocation = null;
        } else {
          _result.gateLocation = _cursor.getString(_cursorIndexOfGateLocation);
        }
        final int _tmp_1;
        _tmp_1 = _cursor.getInt(_cursorIndexOfIsCompleted);
        _result.is_completed = _tmp_1 != 0;
      } else {
        _result = null;
      }
      return _result;
    } finally {
      _cursor.close();
      _statement.release();
    }
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
