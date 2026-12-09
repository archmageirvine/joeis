package irvine.oeis.a379;

import irvine.oeis.SquareDistanceRunSequence;

/**
 * A379880 a(n) is the length of the n-th maximum run of consecutive terms of A377091 in arithmetic progression with common difference 1 or -1.
 * common difference 1 or -1.
 * @author Gregory Morse
 */
public class A379880 extends SquareDistanceRunSequence {

  /** Construct the sequence. */
  public A379880() {
    super(Measure.UNIT_LENGTH);
  }
}
