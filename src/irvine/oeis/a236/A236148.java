package irvine.oeis.a236;

import irvine.oeis.PaletteBlockColorArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A236148
 * @author Gregory Morse
 */
public class A236148 extends ArraySelector {

  /** Construct the sequence. */
  public A236148() {
    super(1, new PaletteBlockColorArray(3, false), 1, 1, n -> new int[] {n, 1}, true);
  }
}
