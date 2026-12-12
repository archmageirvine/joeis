package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236150
 * @author Gregory Morse
 */
public class A236150 extends ArraySelector {

  /** Construct the sequence. */
  public A236150() {
    super(1, new PaletteBlockColorArray(3, false), 1, 1, n -> new int[] {n, 3}, true);
  }
}
