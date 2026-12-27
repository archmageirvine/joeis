package irvine.oeis.a353;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A353886 Nonnegative numbers k such that k^2 + k + 1 is squarefree.
 * @author Gregory Morse
 */
public class A353886 extends FilterSequence {

  /** Construct the sequence. */
  public A353886() {
    super(1, new LambdaSequence(0, Z::valueOf), n -> Predicates.SQUARE_FREE.is(n.square().add(n).add(1)));
  }
}
