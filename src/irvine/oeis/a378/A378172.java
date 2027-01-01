package irvine.oeis.a378;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A378172 Numbers m such that k = 4*m is powerful while both 4*m-1 and 4*m+1 are squarefree.
 * @author Gregory Morse
 */
public class A378172 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A378172() {
    super(1, new FilterSequence(1, new A001694(), n -> n.mod(4) == 0 && Predicates.SQUARE_FREE.is(n.subtract(1)) && Predicates.SQUARE_FREE.is(n.add(1))), n -> n.divide(4));
  }
}
