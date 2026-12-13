package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236133 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the upper median plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236133 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236133() {
    super(4, -1, 1, 1, 1);
  }
}
