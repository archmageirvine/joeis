package irvine.oeis.a236;

import irvine.oeis.RankedBlockColorArray;

/**
 * A236087 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the difference of the upper median and the minimum in each 2X2 subblock.
 * @author Gregory Morse
 */
public class A236087 extends RankedBlockColorArray {

  /** Construct the sequence. */
  public A236087() {
    super(4, -1, 0, 1, 0);
  }
}
