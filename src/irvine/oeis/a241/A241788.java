package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A241788 Triangular numbers which have one or more occurrences of exactly five different digits.
 * @author Gregory Morse
 */
public class A241788 extends FilterSequence {

  /** Construct the sequence. */
  public A241788() {
    super(1, new A000217(), t -> Functions.DISTINCT_DIGIT_COUNT.i(t) == 5);
  }
}
