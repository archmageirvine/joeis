package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230700 Number of (n+3)X(n+3) 0..2 white square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 3, and upper left element zero.
 * @author Gregory Morse
 */
public class A230700 extends ArraySelector {

  /** Construct the sequence. */
  public A230700() {
    super(1, new DiagonalColorings(3, 3, DiagonalColorings.Side.WHITE, DiagonalColorings.Rule.CYCLIC), 1, 1, n -> new int[] {n, n}, true);
  }
}
