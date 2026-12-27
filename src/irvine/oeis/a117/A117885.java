package irvine.oeis.a117;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A117885 Numbers k such that a regular (k^3-k)-gon can be constructed by means of a ruler and compass.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A117885 extends FiniteSequence {

  /** Construct the sequence. */
  public A117885() {
    super(1, FINITE, new Z[0]);
    // Odd parts of k-1, k, k+1 are pairwise coprime. Each must be
    // a product of distinct Fermat primes. The largest possible even
    // k is F_4-1 since F_5 is composite; the only odd k are 3 and 5.
    for (int k = 2; k <= 1 << 16; ++k) {
      if (Functions.PHI.z(k).bitCount() == 1 && Functions.PHI.z(k - 1).bitCount() == 1 && Functions.PHI.z(k + 1).bitCount() == 1) {
        add(Z.valueOf(k));
      }
    }
  }
}
