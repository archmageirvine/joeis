package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A139587 Non-Fibonacci numbers with non-Fibonacci number of divisors.
 * @author Gregory Morse
 */
public class A139587 extends FilterSequence {

  /** Construct the sequence. */
  public A139587() {
    super(1, new A000027(), n -> !Predicates.FIBONACCI.is(n) && !Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
