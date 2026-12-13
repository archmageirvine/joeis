package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205823 T(n,k) = number of (n+1) X (k+1) 0..2 arrays with the number of clockwise edge increases in every 2 X 2 subblock unequal to the number of counterclockwise edge increases.
 * @author Gregory Morse
 */
public class A205823 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205823() {
    super(3, Rule.UNBALANCED);
  }
}
