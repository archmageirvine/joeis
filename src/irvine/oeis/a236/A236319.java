package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236319 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the maximum plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236319 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236319() {
    super(4, -1, 1, 0, 1);
  }
}
