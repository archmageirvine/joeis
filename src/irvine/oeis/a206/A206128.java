package irvine.oeis.a206;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A206128 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with every 2X2 subblock having nonzero determinant and having the same number of clockwise edge increases as its horizontal and vertical neighbors.
 * @author Gregory Morse
 */
public class A206128 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A206128() {
    super(3, Rule.CONSTANT_NONSINGULAR);
  }
}
