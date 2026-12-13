package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200426 Number of -4..4 arrays x(0..n+2) of n+3 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Gregory Morse
 */
public class A200426 extends ArraySelector {

  /** Construct the sequence. */
  public A200426() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 4});
  }
}
