package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A123193 Natural numbers with number of divisors equal to a Fibonacci number.
 * @author Gregory Morse
 */
public class A123193 extends FilterSequence {

  /** Construct the sequence. */
  public A123193() {
    super(1, new A000027(), n -> Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
