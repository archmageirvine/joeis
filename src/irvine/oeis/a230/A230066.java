package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230066 Number of nX6 0..2 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value 2-x(i,j).
 * @author Gregory Morse
 */
public class A230066 extends ArraySelector {

  /** Construct the sequence. */
  public A230066() {
    super(1, new DiagonalColorings(3, 0, DiagonalColorings.Side.BOTH, DiagonalColorings.Rule.COMPLEMENT), 1, 1, n -> new int[] {n, 6}, true);
  }
}
