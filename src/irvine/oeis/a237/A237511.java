package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237511 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the upper median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237511 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237511() {
    super(3, true, -1, 0, 1, 1);
  }
}
