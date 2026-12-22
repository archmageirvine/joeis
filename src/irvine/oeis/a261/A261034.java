package irvine.oeis.a261;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A261034 Numbers m such that 3*m is squarefree.
 * @author Gregory Morse
 */
public class A261034 extends FilterSequence {

  /** Construct the sequence. */
  public A261034() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Predicates.SQUARE_FREE.is(n.multiply(3)));
  }
}
