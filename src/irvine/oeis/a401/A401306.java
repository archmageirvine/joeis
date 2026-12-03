package irvine.oeis.a401;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001694;

/**
 * A401306 Powerful numbers preceded and followed by 3 consecutive squarefree numbers.
 * @author Gregory Morse
 */
public class A401306 extends FilterSequence {

  /** Construct the sequence. */
  public A401306() {
    super(1, new A001694().skip(1), n -> Predicates.SQUARE_FREE.is(n.subtract(3)) && Predicates.SQUARE_FREE.is(n.subtract(2))
      && Predicates.SQUARE_FREE.is(n.subtract(1)) && Predicates.SQUARE_FREE.is(n.add(1))
      && Predicates.SQUARE_FREE.is(n.add(2)) && Predicates.SQUARE_FREE.is(n.add(3)));
  }
}
