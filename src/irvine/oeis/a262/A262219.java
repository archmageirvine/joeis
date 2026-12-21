package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262219 Minimum number of 9's such that n*[n; 9, ..., 9, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262219 extends LambdaSequence {

  /** Construct the sequence. */
  public A262219() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(9, Z.valueOf(n)).subtract(1));
  }
}
