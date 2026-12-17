package irvine.oeis.a230;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A230790 Number of (n+3)X(2+3) 0..3 arrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A230790 extends ArraySelector {

  /** Construct the sequence. */
  public A230790() {
    super(1, new DiagonalColorings(4, 3, DiagonalColorings.Side.BOTH, DiagonalColorings.Rule.CYCLIC), 1, 1, n -> new int[] {n, 2}, true);
  }
}
