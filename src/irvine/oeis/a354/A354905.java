package irvine.oeis.a354;

import java.util.HashMap;
import java.util.Map;

import irvine.math.z.Z;
import irvine.oeis.Sequence0;

/**
 * A354905 First position of n in A354578, where A354578(k) is the number of integer compositions whose run-sums constitute the k-th composition in standard order (graded reverse-lexicographic, A066099).
 * @author Gregory Morse
 */
public class A354905 extends Sequence0 {

  private final A354578 mCounts = new A354578();
  private final Map<Z, Z> mPositions = new HashMap<>();
  private Z mPosition = Z.NEG_ONE;
  private Z mN = Z.NEG_ONE;

  @Override
  public Z next() {
    mN = mN.add(1);
    // Every positive count n occurs at the one-part composition (2^(n-1)).
    while (!mPositions.containsKey(mN)) {
      mPosition = mPosition.add(1);
      final Z count = mCounts.next();
      if (count.compareTo(mN) >= 0) {
        mPositions.putIfAbsent(count, mPosition);
      }
    }
    return mPositions.remove(mN);
  }
}
