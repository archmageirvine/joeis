package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236202 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays colored with the maximum plus the upper median minus the lower median minus the minimum of every 2 X 2 subblock.
 * @author Gregory Morse
 */
public class A236202 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236202() {
    super(4, -1, -1, 1, 1);
  }
}
