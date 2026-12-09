package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237299 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the minimum minus the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237299 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237299() {
    super(4, false, 1, -1, -1, 1);
  }
}
