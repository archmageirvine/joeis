package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237898 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237898 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237898() {
    super(4, false, 0, 0, -1, 1);
  }
}
