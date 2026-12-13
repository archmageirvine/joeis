package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188845 Number of nX3 binary arrays without the pattern 0 0 1 vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188845 extends ArraySelector {

  /** Construct the sequence. */
  public A188845() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "001", "", "001", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
