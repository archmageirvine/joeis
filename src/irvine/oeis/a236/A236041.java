package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236041 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the difference of the upper median and the lower median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236041 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236041() {
    super(4, 0, -1, 1, 0);
  }
}
