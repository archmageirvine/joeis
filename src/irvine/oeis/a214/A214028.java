package irvine.oeis.a214;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A214028 Entry points for the Pell sequence: smallest k such that n divides A000129(k).
 * @author Gregory Morse
 */
public class A214028 extends LambdaSequence {

  /** Construct the sequence. */
  public A214028() {
    super(1, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(2, Z.valueOf(n)));
  }
}
