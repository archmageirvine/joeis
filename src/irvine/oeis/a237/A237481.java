package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237481 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237481 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237481() {
    super(3, false, 0, 1, 0, 1);
  }
}
