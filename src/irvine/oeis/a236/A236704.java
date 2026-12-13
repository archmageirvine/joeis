package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236704 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the maximum plus the lower median minus the upper median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236704 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236704() {
    super(3, 0, 1, -1, 1);
  }
}
