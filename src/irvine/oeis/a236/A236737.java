package irvine.oeis.a236;

import irvine.oeis.RankedBlockArray;

/**
 * A236737 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A236737 extends RankedBlockArray {

  /** Construct the sequence. */
  public A236737() {
    super(3, false, 0, -1, 1, 0);
  }
}
