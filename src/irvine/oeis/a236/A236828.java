package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236828 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the minimum minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236828 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236828() {
    super(3, false, 1, -1, 0, 1);
  }
}
