package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237099 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237099 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237099() {
    super(3, false, 0, 1, -1, 1);
  }
}
