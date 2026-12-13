package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;

/**
 * A236123 T(n,k)=Number of (n+1)X(k+1) 0..3 arrays colored with the sets of distinct values in every 2X2 subblock.
 * @author Gregory Morse
 */
public class A236123 extends PaletteBlockColorArray {

  /** Construct the sequence. */
  public A236123() {
    super(4, false);
  }
}
