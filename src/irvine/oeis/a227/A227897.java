package irvine.oeis.a227;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A227897 Numbers k such that k^2 + 2 is not squarefree.
 * @author Gregory Morse
 */
public class A227897 extends FilterSequence {

  /** Construct the sequence. */
  public A227897() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Predicates.SQUARE_FREE.is(n.square().add(2)));
  }
}
