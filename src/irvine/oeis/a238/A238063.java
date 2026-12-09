package irvine.oeis.a238;

import irvine.oeis.RankedBlockArray;

/**
 * A238063 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the maximum plus the lower median minus the upper median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A238063 extends RankedBlockArray {

  /** Construct the sequence. */
  public A238063() {
    super(4, true, 0, 1, -1, 1);
  }
}
