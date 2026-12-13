package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188863 Number of n X 6 binary arrays without the pattern 0 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A188863 extends ArraySelector {

  /** Construct the sequence. */
  public A188863() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "01", true),
      1, 1, n -> new int[] {n, 6}, true);
  }
}
