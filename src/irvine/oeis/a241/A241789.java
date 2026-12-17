package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A241789 Triangular numbers which have one or more occurrences of exactly six different digits.
 * @author Gregory Morse
 */
public class A241789 extends FilterSequence {

  /** Construct the sequence. */
  public A241789() {
    super(1, new A000217(), t -> Functions.DISTINCT_DIGIT_COUNT.i(t) == 6);
  }
}
