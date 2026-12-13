package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189616 Number of nX8 binary arrays without the pattern 0 1 0 diagonally, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189616 extends ArraySelector {

  /** Construct the sequence. */
  public A189616() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "010", "010", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
