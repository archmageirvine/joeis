package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236137 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the lower median minus the upper median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236137 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236137() {
    super(4, -1, 1, -1, 1);
  }
}
