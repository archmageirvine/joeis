package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262215 Minimum number of 5's such that n*[n; 5, ..., 5, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262215 extends LambdaSequence {

  /** Construct the sequence. */
  public A262215() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(5, Z.valueOf(n)).subtract(1));
  }
}
