package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189614 Number of nX6 binary arrays without the pattern 0 1 0 diagonally, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189614 extends ArraySelector {

  /** Construct the sequence. */
  public A189614() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "010", "010", true),
      1, 1, n -> new int[] {n, 6}, true);
  }
}
