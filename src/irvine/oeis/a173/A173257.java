package irvine.oeis.a173;

import irvine.oeis.a002.A002144;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A173257 Pell sequence entry points for primes == 1 (mod 4).
 * @author Gregory Morse
 */
public class A173257 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A173257() {
    super(1, new A002144(), n -> FibonacciRecurrenceDivisibility.firstPositiveZero(2, n));
  }
}
