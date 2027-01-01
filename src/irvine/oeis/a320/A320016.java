package irvine.oeis.a320;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.CachedSequence;

/**
 * A320016 a(1) = a(2) = 1; for n &gt; 2, a(n) = A000005(n) * a(A000005(n)), where A000005(n) gives the number of divisors of n.
 * @author Gregory Morse
 */
public class A320016 extends CachedSequence {

  /** Construct the sequence. */
  public A320016() {
    super(1, (self, n) -> {
      if (n.compareTo(Z.TWO) <= 0) {
        return Z.ONE;
      }
      final Z tau = Functions.SIGMA0.z(n);
      return self.a(tau).multiply(tau);
    });
  }
}
