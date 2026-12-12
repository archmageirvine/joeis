package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236120
 * @author Gregory Morse
 */
public class A236120 extends ArraySelector {

  /** Construct the sequence. */
  public A236120() {
    super(1, new PaletteBlockColorArray(4, false), 1, 1, n -> new int[] {n, 1}, true);
  }
}
