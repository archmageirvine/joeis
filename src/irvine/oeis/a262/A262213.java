package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262213 Minimum number of 3's such that n*[n; 3, ..., 3, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262213 extends LambdaSequence {

  /** Construct the sequence. */
  public A262213() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(3, Z.valueOf(n)).subtract(1));
  }
}
