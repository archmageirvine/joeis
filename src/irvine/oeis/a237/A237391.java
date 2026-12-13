package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;

/**
 * A237391 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the maximum plus the upper median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237391 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A237391() {
    super(3, -1, 0, 1, 1);
  }
}
