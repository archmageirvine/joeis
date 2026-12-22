package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262214 Minimum number of 4's such that n*[n; 4, ..., 4, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262214 extends LambdaSequence {

  /** Construct the sequence. */
  public A262214() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(4, Z.valueOf(n)).subtract(1));
  }
}
