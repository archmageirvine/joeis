package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230657 Number of n X n 0..2 black square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230657 extends ArraySelector {

  /** Construct the sequence. */
  public A230657() {
    super(1, new DiagonalColorings(3, 0, DiagonalColorings.Side.BLACK, DiagonalColorings.Rule.COMPLEMENT), 1, 1, n -> new int[] {n, n}, true);
  }
}
