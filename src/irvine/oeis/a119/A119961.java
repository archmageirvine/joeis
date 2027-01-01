package irvine.oeis.a119;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a001.A001358;

/**
 * A119961 Semiprimes that are the sum of two triangular numbers.
 * @author Gregory Morse
 */
public class A119961 extends FilterSequence {

  /** Construct the sequence. */
  public A119961() {
    super(1, new A001358(), n -> Predicates.SUM_OF_2_SQUARES.is(n.multiply(4).add(1)));
  }
}
