package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236035 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the difference of the upper median and the lower median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236035 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236035() {
    super(3, 0, -1, 1, 0);
  }
}
