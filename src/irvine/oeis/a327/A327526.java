package irvine.oeis.a327;

import irvine.factor.factor.Jaguar;
import irvine.factor.util.FactorSequence;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A327526 Maximum uniform divisor of n.
 * @author Gregory Morse
 */
public class A327526 extends Sequence1 {

  private Z mN = Z.ZERO;

  @Override
  public Z next() {
    mN = mN.add(1);
    final FactorSequence fs = Jaguar.factor(mN);
    final Z[] primes = fs.toZArray();
    Z max = Z.ONE;
    for (int k = 1; true; ++k) {
      Z radical = Z.ONE;
      for (final Z p : primes) {
        if (fs.getExponent(p) >= k) {
          radical = radical.multiply(p);
        }
      }
      if (radical.isOne()) {
        return max;
      }
      max = max.max(radical.pow(k));
    }
  }
}
