package irvine.oeis.a133;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A133199 Sum of all n-digit cake numbers.
 * @author Gregory Morse
 */
public class A133199 extends Sequence1 {

  private Z mLimit = Z.ONE;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    mLimit = mLimit.multiply(10);
    // Find the first k with (k^3 + 5k + 6) / 6 >= 10^n.
    final Z target = mLimit.subtract(1).multiply(6);
    Z lo = Z.ZERO;
    Z hi = Z.ONE.shiftLeft((target.bitLength() + 2) / 3);
    while (hi.subtract(lo).compareTo(Z.ONE) > 0) {
      final Z mid = lo.add(hi).divide2();
      if (mid.square().add(5).multiply(mid).compareTo(target) < 0) {
        lo = mid;
      } else {
        hi = mid;
      }
    }
    // Sum binomial(k+1, 3) + k + 1 for 0 <= k < hi.
    final Z prev = mSum;
    mSum = Binomial.binomial(hi.add(1), Z.FOUR).add(hi.multiply(hi.add(1)).divide2());
    return mSum.subtract(prev);
  }
}
