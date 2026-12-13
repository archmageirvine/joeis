package irvine.oeis.a276;

import irvine.math.z.Z;
import irvine.oeis.DirectSequence;
import irvine.oeis.Sequence1;

/**
 * A276946 Inverse permutation to A276945.
 * @author Gregory Morse
 */
public class A276946 extends Sequence1 {

  private final DirectSequence mShift = DirectSequence.create(new A276154());
  private Z mN = Z.ZERO;

  private Z rank(final Z n) {
    Z lo = Z.ZERO;
    Z hi = n;
    while (lo.compareTo(hi) < 0) {
      final Z mid = lo.add(hi).add(1).divide2();
      if (mShift.a(mid).compareTo(n) <= 0) {
        lo = mid;
      } else {
        hi = mid.subtract(1);
      }
    }
    return lo;
  }

  @Override
  public Z next() {
    mN = mN.add(1);
    Z seed = mN;
    long col = 1;
    Z count = rank(seed);
    // Appending a primorial digit is strictly increasing. Undo the
    // shifts, then rank the first complement term by subtraction.
    while (mShift.a(count).equals(seed)) {
      seed = count;
      ++col;
      count = rank(seed);
    }
    final Z row = seed.subtract(count);
    final Z diagonal = row.add(col - 2);
    return diagonal.multiply(diagonal.add(1)).divide2().add(row);
  }
}
