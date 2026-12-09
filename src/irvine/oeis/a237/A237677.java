package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237677 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237677 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237677() {
    super(4, true, 1, 0, 1, 1);
  }
}
