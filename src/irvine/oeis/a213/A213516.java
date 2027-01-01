package irvine.oeis.a213;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A213516 Triangular numbers having only 1 or 2 different digits in base 10.
 * @author Gregory Morse
 */
public class A213516 extends FilterSequence {

  /** Construct the sequence. */
  public A213516() {
    super(1, new A000217(), n -> Functions.DISTINCT_DIGIT_COUNT.i(n) <= 2);
  }
}
