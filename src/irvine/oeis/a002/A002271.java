package irvine.oeis.a002;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A002271 Numbers m such that all odd numbers k, 1 &lt; k &lt; m, relatively prime to m are primes.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A002271 extends FiniteSequence {

  /** Construct the sequence. */
  public A002271() {
    super(1, FINITE, new Z[0]);
    // For p the least odd prime not dividing m, p^2 is the least
    // odd composite coprime to m. For p >= 13 the product of the
    // preceding odd primes exceeds p^2 (induct by Bertrand's postulate).
    for (int m = 2; m < 13 * 13; ++m) {
      int p = 3;
      while (m % p == 0) {
        p = Functions.NEXT_PRIME.i(p);
      }
      if (p * p >= m) {
        add(Z.valueOf(m));
      }
    }
  }
}
