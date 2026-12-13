package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200433 Number of -n..n arrays x(0..5) of 6 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200433 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200433() {
    super(6, true);
  }
}
