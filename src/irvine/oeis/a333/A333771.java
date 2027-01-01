package irvine.oeis.a333;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A333771 Triangular numbers that are the product of four distinct primes.
 * @author Gregory Morse
 */
public class A333771 extends FilterSequence {

  /** Construct the sequence. */
  public A333771() {
    super(1, new A000217(), n -> !n.isZero() && Functions.OMEGA.i(n) == 4 && Predicates.SQUARE_FREE.is(n));
  }
}
