package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237538 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the upper median minus the lower median of every 2X2 subblock equal.
 * @author Gregory Morse
 */
public class A237538 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237538() {
    super(4, false, 0, -1, 1, 0);
  }
}
