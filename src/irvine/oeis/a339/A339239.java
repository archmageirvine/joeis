package irvine.oeis.a339;

import java.util.ArrayDeque;
import java.util.Queue;

import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A339239 Binary self numbers (A010061) with a record gap to the next binary self number.
 * @author Gregory Morse
 */
public class A339239 extends Sequence1 {

  private final Queue<Z> mRecords = new ArrayDeque<>();
  private int mN = 0;
  private Z mBest = Z.ZERO;

  private boolean isSelf(final Z n) {
    for (int k = 1; k <= n.bitLength(); ++k) {
      if (n.subtract(k).bitCount() == k) {
        return false;
      }
    }
    return true;
  }

  @Override
  public Z next() {
    while (mRecords.isEmpty()) {
      final Z q = Z.ONE.shiftLeft(++mN);
      Z prev = q;
      while (!isSelf(prev)) {
        prev = prev.subtract(1);
      }
      // Beyond the first self number at or above 2^m+m, all remaining
      // gaps through 2^(m+1) repeat earlier gaps, translated by 2^m+1.
      for (Z t = q.add(1); t.compareTo(q.multiply2()) <= 0; t = t.add(1)) {
        if (isSelf(t)) {
          final Z gap = t.subtract(prev);
          if (gap.compareTo(mBest) > 0) {
            mBest = gap;
            mRecords.add(prev);
          }
          prev = t;
          if (t.compareTo(q.add(mN)) >= 0) {
            break;
          }
        }
      }
    }
    return mRecords.remove();
  }
}
