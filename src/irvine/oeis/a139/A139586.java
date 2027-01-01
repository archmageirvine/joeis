package irvine.oeis.a139;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A139586 Non-Fibonacci numbers with Fibonacci number of divisors.
 * @author Gregory Morse
 */
public class A139586 extends FilterSequence {

  /** Construct the sequence. */
  public A139586() {
    super(1, new A000027(), n -> !Predicates.FIBONACCI.is(n) && Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
