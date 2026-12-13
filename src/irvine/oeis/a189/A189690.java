package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189690 Number of nX3 binary arrays without the pattern 0 0 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A189690 extends ArraySelector {

  /** Construct the sequence. */
  public A189690() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "001", "001", "001", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
