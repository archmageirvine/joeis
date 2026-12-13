package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200435 Number of -n..n arrays x(0..7) of 8 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200435 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200435() {
    super(8, true);
  }
}
