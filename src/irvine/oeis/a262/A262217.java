package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262217 Minimum number of 7's such that n*[n; 7, ..., 7, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262217 extends LambdaSequence {

  /** Construct the sequence. */
  public A262217() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(7, Z.valueOf(n)).subtract(1));
  }
}
