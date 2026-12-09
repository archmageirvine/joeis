package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236746 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the upper median plus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236746 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236746() {
    super(3, false, 0, 1, 1, 0);
  }
}
