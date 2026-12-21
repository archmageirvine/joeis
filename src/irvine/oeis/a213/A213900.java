package irvine.oeis.a213;

import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;

/**
 * A213900 The minimum number of 11's in the relation n*[n,11,11,...,11,n] = [x,...,x] between simple terminating continued fractions.
 * @author Gregory Morse
 */
public class A213900 extends LambdaSequence {

  /** Construct the sequence. */
  public A213900() {
    super(2, n -> FibonacciRecurrenceDivisibility.firstPositiveZero(11, Z.valueOf(n)).subtract(1));
  }
}
