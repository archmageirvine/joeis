package irvine.oeis.a237;

import irvine.oeis.RankedBlockArray;

/**
 * A237463 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays with the maximum plus the lower median of every 2X2 subblock differing from its horizontal and vertical neighbors by exactly one.
 * @author Gregory Morse
 */
public class A237463 extends RankedBlockArray {

  /** Construct the sequence. */
  public A237463() {
    super(3, true, 0, 1, 0, 1);
  }
}
