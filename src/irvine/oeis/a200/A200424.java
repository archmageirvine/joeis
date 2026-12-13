package irvine.oeis.a200;

import irvine.oeis.AdjacentSumWords;
import irvine.oeis.triangle.ArraySelector;

/**
 * A200424 Number of -2..2 arrays x(0..n+2) of n+3 elements with zero sum and no two or three adjacent elements summing to zero.
 * @author Gregory Morse
 */
public class A200424 extends ArraySelector {

  /** Construct the sequence. */
  public A200424() {
    super(1, new AdjacentSumWords(true), 1, n -> new int[] {n, 2});
  }
}
