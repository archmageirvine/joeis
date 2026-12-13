package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236118 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the difference of the maximum and the upper median in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236118 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236118() {
    super(4, 0, 0, -1, 1);
  }
}
