package irvine.oeis.a048;

import irvine.math.predicate.Predicates;
import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.FiniteSequence;

/**
 * A048278 Positive numbers n such that the numbers binomial(n,k) are squarefree for all k = 0..n.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A048278 extends FiniteSequence {

  private static boolean is(final int n) {
    for (int k = 1; k <= n / 2; ++k) {
      if (!Predicates.SQUARE_FREE.is(Binomial.binomial(n, k))) {
        return false;
      }
    }
    return true;
  }

  /** Construct the sequence. */
  public A048278() {
    super(1, FINITE, new Z[0]);
    // Granville and Ramare, Section 2: no later row qualifies.
    for (int n = 1; n <= 23; ++n) {
      if (is(n)) {
        add(Z.valueOf(n));
      }
    }
  }
}
