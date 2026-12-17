package irvine.oeis.a231;

import irvine.oeis.array.DiagonalColorings;
import irvine.oeis.triangle.ArraySelector;

/**
 * A231022 Number of (n+3) X (6+3) 0..3 black square subarrays x(i,j) with each element diagonally or antidiagonally next to at least one element with value (x(i,j)+1) mod 4, and upper left element zero.
 * @author Gregory Morse
 */
public class A231022 extends ArraySelector {

  /** Construct the sequence. */
  public A231022() {
    super(1, new DiagonalColorings(4, 3, DiagonalColorings.Side.BLACK, DiagonalColorings.Rule.CYCLIC), 1, 1, n -> new int[] {n, 6}, true);
  }
}
