package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236902 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the upper median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236902 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236902() {
    super(3, false, 0, 0, 1, 1);
  }
}
