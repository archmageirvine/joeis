package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262211 Minimum number of 12's such that n*[n; 12, ..., 12, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262211 extends LambdaSequence {

  /** Construct the sequence. */
  public A262211() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(12, Z.valueOf(n)).subtract(1));
  }
}
