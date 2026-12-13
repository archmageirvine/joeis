package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188566 Number of nX8 binary arrays without the pattern 1 1 1 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A188566 extends ArraySelector {

  /** Construct the sequence. */
  public A188566() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "111", "111", "111", "", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
