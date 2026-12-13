package irvine.oeis.a205;

import irvine.oeis.ClockwiseBlockArray;

/**
 * A205466 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the number of clockwise edge increases in every 2X2 subblock differing from each horizontal or vertical neighbor.
 * @author Gregory Morse
 */
public class A205466 extends ClockwiseBlockArray {

  /** Construct the sequence. */
  public A205466() {
    super(4, Rule.NEIGHBOR_DIFFERENT);
  }
}
