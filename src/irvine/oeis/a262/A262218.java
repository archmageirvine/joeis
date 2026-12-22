package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262218 Minimum number of 8's such that n*[n; 8, ..., 8, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262218 extends LambdaSequence {

  /** Construct the sequence. */
  public A262218() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(8, Z.valueOf(n)).subtract(1));
  }
}
