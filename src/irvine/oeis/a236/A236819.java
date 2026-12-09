package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236819 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the lower median minus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236819 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236819() {
    super(3, false, -1, 1, 0, 1);
  }
}
