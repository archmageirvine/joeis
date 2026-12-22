package irvine.oeis.a375;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A375497 Numbers k such that 16*k^4 - 1 is squarefree.
 * @author Gregory Morse
 */
public class A375497 extends FilterSequence {

  /** Construct the sequence. */
  public A375497() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> Predicates.SQUARE_FREE.is(n.pow(4).multiply(16).subtract(1)));
  }
}
