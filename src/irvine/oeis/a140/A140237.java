package irvine.oeis.a140;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A140237 A number n is included if (Sum_{k=1..n} d(k)) is divisible by d(n), where d(n) is the number of positive divisors of n.
 * @author Gregory Morse
 */
public class A140237 extends Sequence1 {

  private long mN;
  private Z mSum = Z.ZERO;

  @Override
  public Z next() {
    while (true) {
      final long tau = Functions.SIGMA0.l(++mN);
      mSum = mSum.add(tau);
      if (mSum.mod(tau) == 0) {
        return Z.valueOf(mN);
      }
    }
  }
}
