package irvine.oeis.a387;

import irvine.math.z.Binomial;
import irvine.math.z.Z;
import irvine.oeis.RunRestrictedCompositions;

/**
 * A387637 Number of compositions of n such that within in each maximal run of k's, up to k parts within that run can be marked.
 * @author Gregory Morse
 */
public class A387637 extends RunRestrictedCompositions {

  /** Construct the sequence. */
  public A387637() {
    super(0, (p, k) -> {
      Z total = Z.ONE;
      for (int j = 1; j <= Math.min(k, p); ++j) {
        total = total.add(Binomial.binomial(k, j));
      }
      return total;
    });
  }
}
