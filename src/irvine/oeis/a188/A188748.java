package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188748 Number of 3 X n binary arrays without the pattern 1 1 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A188748 extends ArraySelector {

  /** Construct the sequence. */
  public A188748() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "111", "111", "111", true),
      1, 1, n -> new int[] {3, n}, true);
  }
}
