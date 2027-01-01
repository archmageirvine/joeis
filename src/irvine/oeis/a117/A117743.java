package irvine.oeis.a117;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a109.A109611;

/**
 * A117743 Chen primes that are not Fibonacci numbers.
 * @author Gregory Morse
 */
public class A117743 extends FilterSequence {

  /** Construct the sequence. */
  public A117743() {
    super(1, new A109611(), n -> !Predicates.FIBONACCI.is(n));
  }
}
