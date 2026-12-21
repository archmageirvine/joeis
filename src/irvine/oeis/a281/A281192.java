package irvine.oeis.a281;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A281192 Numbers with no squarefree neighbors.
 * @author Gregory Morse
 */
public class A281192 extends FilterSequence {

  /** Construct the sequence. */
  public A281192() {
    super(1, new LambdaSequence(1, Z::valueOf), n ->
      (!Predicates.SQUARE_FREE.is(n.subtract(1))) && (!Predicates.SQUARE_FREE.is(n.add(1))));
  }
}
