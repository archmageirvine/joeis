package irvine.oeis.a247;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A247096 Numbers k such that (k^2 - 2) and (k^2 + 2) are not squarefree.
 * @author Gregory Morse
 */
public class A247096 extends FilterSequence {

  /** Construct the sequence. */
  public A247096() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!Predicates.SQUARE_FREE.is(n.square().subtract(2))) && (!Predicates.SQUARE_FREE.is(n.square().add(2))));
  }
}
