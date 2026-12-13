package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189068 Number of 6Xn binary arrays without the pattern 0 1 0 antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189068 extends ArraySelector {

  /** Construct the sequence. */
  public A189068() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "", "010", true),
      1, 1, n -> new int[] {6, n}, true);
  }
}
