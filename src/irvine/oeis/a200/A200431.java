package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;

/**
 * A200431 Number of -n..n arrays x(0..3) of 4 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A200431 extends AdjacentSumWords.FixedLength {

  /** Construct the sequence. */
  public A200431() {
    super(4, true);
  }
}
