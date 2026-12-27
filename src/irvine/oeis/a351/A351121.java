package irvine.oeis.a351;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A351121 Numbers k such that k^2 - k + 1 is not squarefree.
 * @author Gregory Morse
 */
public class A351121 extends FilterSequence {

  /** Construct the sequence. */
  public A351121() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Predicates.SQUARE_FREE.is(n.square().subtract(n).add(1)));
  }
}
