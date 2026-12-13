package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236142 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the upper median plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236142 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236142() {
    super(4, 1, -1, 1, 1);
  }
}
