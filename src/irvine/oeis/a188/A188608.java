package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188608 Number of 3Xn binary arrays without the pattern 1 1 0 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188608 extends ArraySelector {

  /** Construct the sequence. */
  public A188608() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "110", "110", "110", "110", true),
      1, 1, n -> new int[] {3, n}, true);
  }
}
