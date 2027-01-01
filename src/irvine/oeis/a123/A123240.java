package irvine.oeis.a123;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A123240 Natural numbers with number of divisors not equal to a Fibonacci number.
 * @author Gregory Morse
 */
public class A123240 extends FilterSequence {

  /** Construct the sequence. */
  public A123240() {
    super(1, new A000027(), n -> !Predicates.FIBONACCI.is(Functions.SIGMA0.z(n)));
  }
}
