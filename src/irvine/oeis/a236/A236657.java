package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236657 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the sum of the upper and lower median values of each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236657 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236657() {
    super(4, 0, 1, 1, 0);
  }
}
