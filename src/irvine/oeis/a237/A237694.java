package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237694 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237694 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237694() {
    super(4, false, 1, -1, 1, 1);
  }
}
