package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188995 Number of 5Xn binary arrays without the pattern 0 0 1 antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188995 extends ArraySelector {

  /** Construct the sequence. */
  public A188995() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "", "", "001", true),
      1, 1, n -> new int[] {5, n}, true);
  }
}
