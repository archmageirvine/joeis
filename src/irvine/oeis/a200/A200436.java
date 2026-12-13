package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200436 Number of -n..n arrays x(0..8) of 9 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200436 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200436() {
    super(9, true);
  }
}
