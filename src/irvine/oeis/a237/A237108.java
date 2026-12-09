package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237108 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum minus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237108 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237108() {
    super(3, false, 0, 0, -1, 1);
  }
}
