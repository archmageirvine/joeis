package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;

/**
 * A237182 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the maximum plus the minimum minus the lower median of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237182 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A237182() {
    super(3, 1, -1, 0, 1);
  }
}
