package irvine.oeis.a097;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A097823 Numbers n such that n^2+n+41 (Euler's "prime generating polynomial") is not squarefree.
 * @author Gregory Morse
 */
public class A097823 extends FilterSequence {

  /** Construct the sequence. */
  public A097823() {
    super(1, new LambdaSequence(1, Z::valueOf), n -> !Predicates.SQUARE_FREE.is(n.square().add(n).add(41)));
  }
}
