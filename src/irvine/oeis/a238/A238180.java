package irvine.oeis.a238;

import irvine.oeis.RankedBlockArray;

/**
 * A238180 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A238180 extends RankedBlockArray {

  /** Construct the sequence. */
  public A238180() {
    super(3, false, 1, 0, 0, 1);
  }
}
