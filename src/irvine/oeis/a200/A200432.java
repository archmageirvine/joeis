package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200432 Number of -n..n arrays x(0..4) of 5 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200432 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200432() {
    super(5, true);
  }
}
