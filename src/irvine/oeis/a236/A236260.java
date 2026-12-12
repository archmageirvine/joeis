package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236260
 * @author Gregory Morse
 */
public class A236260 extends ArraySelector {

  /** Construct the sequence. */
  public A236260() {
    super(1, new PaletteBlockColorArray(4, true), 1, 1, n -> new int[] {n, 2}, true);
  }
}
