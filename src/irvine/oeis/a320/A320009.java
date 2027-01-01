package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A320009 a(0) = 1; for n &gt; 0, a(n) = A000005(n) * a(n-A000005(n)), where A000005(n) gives the number of divisors of n.
 * @author Gregory Morse
 */
public class A320009 extends CachedSequence {

  /** Construct the sequence. */
  public A320009() {
    super(0, (self, n) -> {
      if (n.isZero()) {
        return Z.ONE;
      }
      final Z tau = Functions.SIGMA0.z(n);
      return self.a(n.subtract(tau)).multiply(tau);
    });
  }
}
