package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236127 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the upper median minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236127 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236127() {
    super(4, 0, -1, 1, 1);
  }
}
