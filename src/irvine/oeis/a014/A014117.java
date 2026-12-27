package irvine.oeis.a014;

import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A014117 Numbers k such that m^(k+1) == m (mod k) holds for all m.
 * @author Sean A. Irvine
 * @author Gregory Morse
 */
public class A014117 extends FiniteSequence {

  // k must be squarefree and p - 1 must divide k for each prime p | k.
  // All prime factors of p - 1 are smaller than p, hence already present.
  private void extend(final int k, final int last) {
    add(Z.valueOf(k));
    for (int p = last + 1; p <= k + 1; ++p) {
      if (k % (p - 1) == 0 && Z.valueOf(p).isPrime()) {
        extend(k * p, p);
      }
    }
  }

  /** Construct the sequence. */
  public A014117() {
    super(1, FINITE, new Z[0]);
    extend(1, 1);
  }
}
