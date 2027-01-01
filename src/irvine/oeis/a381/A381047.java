package irvine.oeis.a381;

import irvine.math.function.Functions;
import irvine.math.predicate.Predicates;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A381047 Numbers k such that Fibonacci(k) is a happy number.
 * @author Gregory Morse
 */
public class A381047 extends FilterSequence {

  /** Construct the sequence. */
  public A381047() {
    super(1, new A000027(), n -> Predicates.HAPPY.is(Functions.FIBONACCI.z(n)));
  }
}
