package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A241792 Triangular numbers which have one or more occurrences of exactly nine different digits.
 * @author Gregory Morse
 */
public class A241792 extends FilterSequence {

  /** Construct the sequence. */
  public A241792() {
    super(1, new A000217(), t -> Functions.DISTINCT_DIGIT_COUNT.i(t) == 9);
  }
}
