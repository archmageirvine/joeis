package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206311 Number of (n+1)X2 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock equal to two, and every 2X2 determinant nonzero.
 * @author Gregory Morse
 */
public class A206311 extends ArraySelector {

  /** Construct the sequence. */
  public A206311() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 1}, true);
  }
}
