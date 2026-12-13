package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236157 Number of (n+1) X (1+1) 0..2 arrays colored with the sets of distinct values in every 2 X 2 subblock, with new values 0..2 introduced row-major order.
 * @author Gregory Morse
 */
public class A236157 extends ArraySelector {

  /** Construct the sequence. */
  public A236157() {
    super(1, new PaletteBlockColorArray(3, true), 1, 1, n -> new int[] {n, 1}, true);
  }
}
