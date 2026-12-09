package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237167 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237167 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237167() {
    super(3, false, 1, -1, -1, 1);
  }
}
