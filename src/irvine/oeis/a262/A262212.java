package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262212 Minimum number of 2's such that n*[n; 2, ..., 2, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262212 extends LambdaSequence {

  /** Construct the sequence. */
  public A262212() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(2, Z.valueOf(n)).subtract(1));
  }
}
