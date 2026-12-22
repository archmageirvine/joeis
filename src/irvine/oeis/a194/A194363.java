package irvine.oeis.a194;

import irvine.oeis.a000.A000040;
import irvine.oeis.recur.FibonacciRecurrenceDivisibility;
import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A194363 Lucas entry points: smallest m &gt;= 0 such that the n-th prime divides Lucas(m), or -1 if there is no such m.
 * @author Gregory Morse
 */
public class A194363 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A194363() {
    super(1, new A000040(), FibonacciRecurrenceDivisibility::lucasZero);
  }
}
