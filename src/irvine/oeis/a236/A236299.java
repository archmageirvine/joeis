package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236299 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the upper median plus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236299 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236299() {
    super(4, 1, 0, 1, 1);
  }
}
