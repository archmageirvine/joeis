package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205520 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the number of clockwise edge increases in every 2X2 subblock differing from each horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A205520 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205520() {
    super(3, Rule.NEIGHBOR_DIFFERENT);
  }
}
