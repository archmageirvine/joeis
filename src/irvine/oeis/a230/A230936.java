package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230936 Number of white-square subarrays of (n+2) X (n+2) 0..3 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, no adjacent elements equal, and upper left element zero.
 * @author Gregory Morse
 */
public class A230936 extends ArraySelector {

  /** Construct the sequence. */
  public A230936() {
    super(1, new DiagonalColorings(4, 2, DiagonalColorings.Side.WHITE, DiagonalColorings.Rule.PROPER), 1, 1, n -> new int[] {n, n}, true);
  }
}
