package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188828 Number of 6 X n binary arrays without the pattern 0 1 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A188828 extends ArraySelector {

  /** Construct the sequence. */
  public A188828() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "", "01", "01", true),
      1, 1, n -> new int[] {6, n}, true);
  }
}
