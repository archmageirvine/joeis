package irvine.oeis.a117;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A117382 Primes not expressible as the sum of two triangular numbers.
 * @author Gregory Morse
 */
public class A117382 extends FilterSequence {

  /** Construct the sequence. */
  public A117382() {
    super(0, new A000040(), n -> !Predicates.SUM_OF_2_SQUARES.is(n.multiply(4).add(1)));
  }
}
