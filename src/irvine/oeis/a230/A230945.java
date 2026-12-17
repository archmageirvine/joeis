package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230945 Number of (n+3)X(4+3) 0..3 white square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230945 extends ArraySelector {

  /** Construct the sequence. */
  public A230945() {
    super(1, new DiagonalColorings(4, 3, DiagonalColorings.Side.WHITE, DiagonalColorings.Rule.CYCLIC), 1, 1, n -> new int[] {n, 4}, true);
  }
}
