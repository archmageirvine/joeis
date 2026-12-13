package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236669 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the maximum plus the lower median minus the upper median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236669 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236669() {
    super(3, -1, 1, -1, 1);
  }
}
