package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A139590 Fibonacci numbers with a non-Fibonacci number of divisors.
 * @author Gregory Morse
 */
public class A139590 extends FilterSequence {

  /** Construct the sequence. */
  public A139590() {
    super(1, new A000045(), n -> n.signum() > 0 && !Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
