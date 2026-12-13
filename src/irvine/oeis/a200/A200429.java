package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200429 Number of -7..7 arrays x(0..n+2) of n+3 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Gregory Morse
 */
public class A200429 extends ArraySelector {

  /** Construct the sequence. */
  public A200429() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 7});
  }
}
