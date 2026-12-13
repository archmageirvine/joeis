package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200437 Number of -n..n arrays x(0..9) of 10 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200437 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200437() {
    super(10, true);
  }
}
