package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200434 Number of -n..n arrays x(0..6) of 7 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200434 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200434() {
    super(7, true);
  }
}
