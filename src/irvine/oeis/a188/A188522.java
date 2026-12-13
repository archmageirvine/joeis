package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188522 Number of nX8 binary arrays without the pattern 1 1 0 diagonally, vertically or horizontally.
 * @author Gregory Morse
 */
public class A188522 extends ArraySelector {

  /** Construct the sequence. */
  public A188522() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "110", "110", "110", "", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
