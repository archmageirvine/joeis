package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237921 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays with the upper median plus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237921 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237921() {
    super(4, true, 0, 1, 1, 0);
  }
}
