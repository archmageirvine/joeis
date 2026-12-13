package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236259 Number of (n+1)X(1+1) 0..3 arrays colored with the sets of distinct values in every 2X2 subblock, with new values 0..3 introduced row-major order.
 * @author Gregory Morse
 */
public class A236259 extends ArraySelector {

  /** Construct the sequence. */
  public A236259() {
    super(1, new PaletteBlockColorArray(4, true), 1, 1, n -> new int[] {n, 1}, true);
  }
}
