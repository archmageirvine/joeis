package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236354 T(n,k)=Number of (n+1)X(k+1) 0..2 arrays colored with the sum of the upper and lower median values of each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236354 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236354() {
    super(3, 0, 1, 1, 0);
  }
}
