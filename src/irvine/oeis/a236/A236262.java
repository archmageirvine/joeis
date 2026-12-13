package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;

/**
 * A236262 T(n,k) = Number of (n+1) X (k+1) 0..3 arrays colored with the sets of distinct values in every 2 X 2 subblock, with new values 0..3 introduced row-major order.
 * @author Gregory Morse
 */
public class A236262 extends PaletteBlockColorArray {

  /** Construct the sequence. */
  public A236262() {
    super(4, true);
  }
}
