package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236159
 * @author Gregory Morse
 */
public class A236159 extends ArraySelector {

  /** Construct the sequence. */
  public A236159() {
    super(1, new PaletteBlockColorArray(3, true), 1, 1, n -> new int[] {n, 3}, true);
  }
}
