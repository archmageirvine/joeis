package irvine.oeis.a237;

import irvine.oeis.RankedBlockColorArray;

/**
 * A237683 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the upper median plus the lower median minus the minimum of every 2X2 subblock.
 * @author Gregory Morse
 */
public class A237683 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A237683() {
    super(3, -1, 1, 1, 0);
  }
}
