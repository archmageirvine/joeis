package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205954 T(n,k) = number of (n+1) X (k+1) 0..3 arrays with no 2 X 2 subblock having the same number of clockwise edge increases as its horizontal neighbors or the same number of counterclockwise edge increases as its vertical neighbors.
 * @author Gregory Morse
 */
public class A205954 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205954() {
    super(4, Rule.HORIZONTAL_VERTICAL_DIFFERENT);
  }
}
