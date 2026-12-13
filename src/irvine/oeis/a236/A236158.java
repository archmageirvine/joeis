package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236158 Number of (n+1) X (2+1) 0..2 arrays colored with the sets of distinct values in every 2 X 2 subblock, with new values 0..2 introduced row-major order.
 * @author Gregory Morse
 */
public class A236158 extends ArraySelector {

  /** Construct the sequence. */
  public A236158() {
    super(1, new PaletteBlockColorArray(3, true), 1, 1, n -> new int[] {n, 2}, true);
  }
}
