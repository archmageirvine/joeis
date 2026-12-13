package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189695 Number of nX8 binary arrays without the pattern 0 0 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A189695 extends ArraySelector {

  /** Construct the sequence. */
  public A189695() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "001", "001", "001", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
