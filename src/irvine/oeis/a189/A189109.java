package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189109 Number of nX7 binary arrays without the pattern 1 1 0 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A189109 extends ArraySelector {

  /** Construct the sequence. */
  public A189109() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "", "110", "110", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
