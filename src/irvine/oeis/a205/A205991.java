package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A205991 Number of (n+1) X 2 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock equal to two, and every 2 X 2 determinant nonzero.
 * @author Gregory Morse
 */
public class A205991 extends ArraySelector {

  /** Construct the sequence. */
  public A205991() {
    super(1, new ClockwiseBlockArray(3, ClockwiseBlockArray.Rule.TWO_NONSINGULAR), 1, 1, n -> new int[] {n, 1}, true);
  }
}
