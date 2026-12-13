package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236160
 * @author Gregory Morse
 */
public class A236160 extends ArraySelector {

  /** Construct the sequence. */
  public A236160() {
    super(1, new PaletteBlockColorArray(3, true), 1, 1, n -> new int[] {n, 4}, true);
  }
}
