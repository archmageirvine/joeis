package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237494 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the upper median minus the lower median minus the minimum of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237494 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237494() {
    super(4, true, -1, -1, 1, 1);
  }
}
