package irvine.oeis.a363;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a055.A055932;

/**
 * A363814 Intersection of A126706 and A055932.
 * @author Gregory Morse
 */
public class A363814 extends FilterSequence {

  /** Construct the sequence. */
  public A363814() {
    super(1, new A055932(), n -> n.mod(6) == 0 && !Predicates.SQUARE_FREE.is(n));
  }
}
