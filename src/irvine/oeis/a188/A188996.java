package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188996 Number of 6Xn binary arrays without the pattern 0 0 1 antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188996 extends ArraySelector {

  /** Construct the sequence. */
  public A188996() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "", "", "001", true),
      1, 1, n -> new int[] {6, n}, true);
  }
}
