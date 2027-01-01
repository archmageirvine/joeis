package irvine.oeis.a136;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000045;

/**
 * A136174 Fibonacci numbers that contain all the digits 0 to 9 at least once.
 * @author Gregory Morse
 */
public class A136174 extends FilterSequence {

  /** Construct the sequence. */
  public A136174() {
    super(1, new A000045(), n -> Functions.DISTINCT_DIGIT_COUNT.i(n) == 10);
  }
}
