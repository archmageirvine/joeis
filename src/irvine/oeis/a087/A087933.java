package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.Sequence1;

/**
 * A087933 Primes p such that pi(2^k) = p, for some k &gt; 1.
 * @author Sean A. Irvine
 */
public class A087933 extends Sequence1 {

  private long mN = -1;

  @Override
  public Z next() {
    while (true) {
      final Z t = Functions.PRIME_PI.z(Z.ONE.shiftLeft(++mN));
      if (t.isProbablePrime()) {
        return t;
      }
    }
  }
}
