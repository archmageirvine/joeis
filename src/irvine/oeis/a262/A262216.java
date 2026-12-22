package irvine.oeis.a262;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A262216 Minimum number of 6's such that n*[n; 6, ..., 6, n] = [x; ..., x] for some x, where [...] denotes simple continued fractions.
 * @author Gregory Morse
 */
public class A262216 extends LambdaSequence {

  /** Construct the sequence. */
  public A262216() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(6, Z.valueOf(n)).subtract(1));
  }
}
