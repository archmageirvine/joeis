package irvine.oeis.a338;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import irvine.factor.factor.Jaguar;
import irvine.math.z.Z;
import irvine.oeis.Sequence;
import irvine.oeis.Sequence1;
import irvine.oeis.a336.A336957;

/**
 * A338059 The Enots Wolley sequence A336957 with the missing prime powers interpolated.
 * @author Gregory Morse
 */
public class A338059 extends Sequence1 {

  private final Sequence mA = new A336957();
  private final Set<Z> mInserted = new HashSet<>();
  private Z mPrevious = Z.ONE;
  private Z mCurrent = mA.next();
  private Iterator<Z> mRow = Collections.emptyIterator();

  @Override
  public Z next() {
    if (!mRow.hasNext()) {
      final Z next = mA.next();
      final List<Z> row = new ArrayList<>();
      for (final Z p : Jaguar.factor(mCurrent).toZArray()) {
        if (!mPrevious.mod(p).isZero()) {
          for (Z q = p; q.compareTo(next) < 0; q = q.multiply(p)) {
            if (!q.equals(Z.TWO) && mInserted.add(q)) {
              row.add(q);
            }
          }
        }
      }
      Collections.sort(row);
      row.add(0, mCurrent);
      mPrevious = mCurrent;
      mCurrent = next;
      mRow = row.iterator();
    }
    return mRow.next();
  }
}
