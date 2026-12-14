package irvine.oeis.a087;

import irvine.math.function.Functions;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A087760 Numbers n such that the sequence of k&gt;=2 such that k^3 divides {binomial(n*k,k)-n} coincides exactly with the sequence of prime numbers.
 * @author Sean A. Irvine
 */
public class A087760 extends FilterNumberSequence {

  // After Michel Marcus

  /** Construct the sequence. */
  public A087760() {
    super(1, n -> {
      long p = 0;
      final Z zn = Z.valueOf(n);
      for (long k = 2; k < n + 10; ++k) {
        if (Binomial.binomial(zn.multiply(k), k).subtract(n).mod(Z.valueOf(k).pow(3)).isZero()) {
          p = Functions.NEXT_PRIME.l(p);
          if (k != p) {
            return false;
          }
        }
      }
      return true;
    });
  }
}

