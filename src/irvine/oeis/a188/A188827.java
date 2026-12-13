package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188827 Number of 5 X n binary arrays without the pattern 0 1 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A188827 extends ArraySelector {

  /** Construct the sequence. */
  public A188827() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "", "01", "01", true),
      1, 1, n -> new int[] {5, n}, true);
  }
}
