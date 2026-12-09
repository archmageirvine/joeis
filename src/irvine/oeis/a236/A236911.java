package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236911 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the upper median plus the minimum of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236911 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236911() {
    super(4, false, 1, 0, 1, 1);
  }
}
