package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237090 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237090 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237090() {
    super(4, false, -1, 1, 1, 1);
  }
}
