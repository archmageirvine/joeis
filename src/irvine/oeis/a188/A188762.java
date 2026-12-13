package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188762 Number of nX8 binary arrays without the pattern 0 0 1 vertically or horizontally.
 * @author Gregory Morse
 */
public class A188762 extends ArraySelector {

  /** Construct the sequence. */
  public A188762() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "001", "", "", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
