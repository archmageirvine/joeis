package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262220 Minimum number of 10's such that n*[n; 10, ..., 10, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262220 extends LambdaSequence {

  /** Construct the sequence. */
  public A262220() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(10, Z.valueOf(n)).subtract(1));
  }
}
