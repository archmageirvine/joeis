package irvine.oeis.a368;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A368509 Irregular triangle read by rows. A variation on the inventory sequence A342585. See Comments and Example sections for details.
 * @author Gregory Morse
 */
public class A368509 extends Sequence1 {
  private final Map<Z, Z> mRowCounts = new HashMap<>();
  private final Map<Z, Z> mColumnCounts = new HashMap<>();
  private final List<Set<Z>> mColumns = new ArrayList<>();
  private final Set<Z> mRow = new HashSet<>();
  private int mColumn = 0;
  private boolean mStartRow = false;

  @Override
  public Z next() {
    final Z label = Z.valueOf(mColumn / 2);
    final boolean countRows = (mColumn & 1) == 0;
    final Z count = (countRows ? mRowCounts : mColumnCounts).getOrDefault(label, Z.ZERO);
    if (mRow.add(count)) {
      mRowCounts.merge(count, Z.ONE, Z::add);
    }
    if (mColumn == mColumns.size()) {
      mColumns.add(new HashSet<>());
    }
    if (mColumns.get(mColumn++).add(count)) {
      mColumnCounts.merge(count, Z.ONE, Z::add);
    }
    if (countRows) {
      mStartRow = count.isZero();
    } else if (mStartRow || count.isZero()) {
      mColumn = 0;
      mRow.clear();
    }
    return count;
  }
}
