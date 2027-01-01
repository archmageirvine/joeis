package irvine.oeis.a342;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A342665 Numbers k for which phi(k)+1 is a multiple of d(k), where phi is Euler totient function (A000010) and d(n) gives the number of divisors of n (A000005).
 * @author Gregory Morse
 */
public class A342665 extends Sequence1 {

  private long mN = 0;

  @Override
  public Z next() {
    // For k > 2, phi(k) + 1 is odd, so tau(k) must be odd and k a square.
    if (mN < 2) {
      return Z.valueOf(++mN);
    }
    while (true) {
      final Z k = Z.valueOf(mN++).square();
      if (Functions.PHI.z(k).add(1).mod(Functions.SIGMA0.z(k)).isZero()) {
        return k;
      }
    }
  }
}
