package irvine.oeis.a398;

import irvine.math.predicate.Predicates;
import irvine.math.z.Z;
import irvine.oeis.FilterSequence;
import irvine.oeis.LambdaSequence;

/**
 * A398950 Numbers k such that k, k+2, and k+4 are all squarefree.
 * @author Gregory Morse
 */
public class A398950 extends FilterSequence {

  /** Construct the sequence. */
  public A398950() {
    super(1, new LambdaSequence(0, k -> Z.valueOf(k).multiply(2).add(1)), n ->
      Predicates.SQUARE_FREE.is(n) && Predicates.SQUARE_FREE.is(n.add(2)) && Predicates.SQUARE_FREE.is(n
        .add(4)));
  }
}
