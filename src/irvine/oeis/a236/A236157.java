package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236157
 * @author Gregory Morse
 */
public class A236157 extends ArraySelector {

  /** Construct the sequence. */
  public A236157() {
    super(1, new PaletteBlockColorArray(3, true), 1, 1, n -> new int[] {n, 1}, true);
  }
}
