package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189260 Number of nX5 binary arrays without the pattern 0 0 1 diagonally, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189260 extends ArraySelector {

  /** Construct the sequence. */
  public A189260() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "", "001", "001", true),
      1, 1, n -> new int[] {n, 5}, true);
  }
}
