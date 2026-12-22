package irvine.oeis.a276;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A276378 Numbers k such that 6*k is squarefree.
 * @author Gregory Morse
 */
public class A276378 extends FilterSequence {

  /** Construct the sequence. */
  public A276378() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Predicates.SQUARE_FREE.is(n.multiply(6)));
  }
}
