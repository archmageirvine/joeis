package irvine.oeis.a241;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000217;

/**
 * A241790 Triangular numbers which have one or more occurrences of exactly seven different digits.
 * @author Gregory Morse
 */
public class A241790 extends FilterSequence {

  /** Construct the sequence. */
  public A241790() {
    super(1, new A000217(), t -> Functions.DISTINCT_DIGIT_COUNT.i(t) == 7);
  }
}
