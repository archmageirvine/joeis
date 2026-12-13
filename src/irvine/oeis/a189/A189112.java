package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189112 Number of 4Xn binary arrays without the pattern 1 1 0 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A189112 extends ArraySelector {

  /** Construct the sequence. */
  public A189112() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "", "110", "110", true),
      1, 1, n -> new int[] {4, n}, true);
  }
}
