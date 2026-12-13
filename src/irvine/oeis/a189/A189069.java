package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189069 Number of 7Xn binary arrays without the pattern 0 1 0 antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189069 extends ArraySelector {

  /** Construct the sequence. */
  public A189069() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "", "010", true),
      1, 1, n -> new int[] {7, n}, true);
  }
}
