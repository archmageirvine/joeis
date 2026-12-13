package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205922 Number of (n+1)X5 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock equal to one, and every 2X2 determinant nonzero.
 * @author Gregory Morse
 */
public class A205922 extends ArraySelector {

  /** Construct the sequence. */
  public A205922() {
    super(1, new ClockwiseBlockArray(4, ClockwiseBlockArray.Rule.ONE_NONSINGULAR), 1, 1, n -> new int[] {n, 4}, true);
  }
}
