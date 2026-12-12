package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236121
 * @author Gregory Morse
 */
public class A236121 extends ArraySelector {

  /** Construct the sequence. */
  public A236121() {
    super(1, new PaletteBlockColorArray(4, false), 1, 1, n -> new int[] {n, 2}, true);
  }
}
