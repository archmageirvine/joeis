package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206676 T(n,k) = number of (n+1) X (k+1) 0..2 arrays with no 2 X 2 subblock having the same number of clockwise edge increases as its horizontal neighbors or the same number of counterclockwise edge increases as its vertical neighbors.
 * @author Gregory Morse
 */
public class A206676 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206676() {
    super(3, Rule.HORIZONTAL_VERTICAL_DIFFERENT);
  }
}
