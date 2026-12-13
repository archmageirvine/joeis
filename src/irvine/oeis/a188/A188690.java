package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188690 Number of nX4 binary arrays without the pattern 0 1 0 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188690 extends ArraySelector {

  /** Construct the sequence. */
  public A188690() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "010", "010", "010", true),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
