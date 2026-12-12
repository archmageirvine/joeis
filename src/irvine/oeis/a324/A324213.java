package irvine.oeis.a324;

import irvine.factor.factor.Jaguar;
import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A324213 Number of k with 0 &lt;= k &lt;= sigma(n) such that n-k and 2n-sigma(n) are relatively prime.
 * @author Gregory Morse
 */
public class A324213 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final Z sigma = Functions.SIGMA1.z(mN);
    final Z d = mN.multiply2().subtract(sigma).abs();
    if (d.isZero()) {
      return Z.TWO; // The interval is [-n,n], so precisely -1 and 1 qualify.
    }
    final Z left = sigma.subtract(mN);
    Z sum = Z.ZERO;
    for (final Z k : Jaguar.factor(d).divisors()) {
      final int mu = Functions.MOBIUS.i(k);
      if (mu != 0) {
        // Count multiples of k in [-left,n], including zero.
        final Z multiples = left.divide(k).add(mN.divide(k)).add(1);
        sum = sum.signedAdd(mu == 1, multiples);
      }
    }
    return sum;
  }
}
