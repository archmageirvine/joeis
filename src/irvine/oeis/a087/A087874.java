package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A087874 a(n) = PrimePi(PrimePi(n-1)) + a(n - a(n-1)).
 * @author Sean A. Irvine
 */
public class A087874 extends CachedSequence {

  /** Construct the sequence. */
  public A087874() {
    super(1, Long.class, (self, n) -> {
      if (n <= 2) {
        return Z.ONE;
      }
      return Functions.PRIME_PI.z(Functions.PRIME_PI.l(n - 1)).add(self.a(n - self.a(n - 1).longValueExact()));
    });
  }
}
