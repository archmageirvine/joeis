package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A241787 Triangular numbers which have one or more occurrences of exactly four different digits.
 * @author Gregory Morse
 */
public class A241787 extends FilterSequence {

  /** Construct the sequence. */
  public A241787() {
    super(1, new A000217(), t -> Functions.DISTINCT_DIGIT_COUNT.i(t) == 4);
  }
}
