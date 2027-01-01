package irvine.oeis.a403;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterNumberSequence;

/**
 * A403686 Numbers k such that (6^k - 1)/5 is squarefree.
 * @author Sean A. Irvine
 */
public class A403686 extends FilterNumberSequence {

  /** Construct the sequence. */
  public A403686() {
    super(1, k -> Predicates.SQUARE_FREE.is(Z.SIX.pow(k).subtract(1).divide(5)));
  }
}
