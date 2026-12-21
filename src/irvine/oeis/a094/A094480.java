package irvine.oeis.a094;

import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000040;

/**
 * A094480 Unhappy primes, primes that are also unhappy numbers.
 * @author Gregory Morse
 */
public class A094480 extends FilterSequence {

  /** Construct the sequence. */
  public A094480() {
    super(1, new A000040(), p -> !Predicates.HAPPY.is(p));
  }
}
