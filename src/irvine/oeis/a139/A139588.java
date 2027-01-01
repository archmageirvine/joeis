package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a018.A018252;

/**
 * A139588 Nonprime numbers with Fibonacci number of divisors.
 * @author Gregory Morse
 */
public class A139588 extends FilterSequence {

  /** Construct the sequence. */
  public A139588() {
    super(1, new A018252(), n -> Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
