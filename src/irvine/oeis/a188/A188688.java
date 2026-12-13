package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188688 Number of n X n binary arrays without the pattern 0 1 0 diagonally, vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188688 extends ArraySelector {

  /** Construct the sequence. */
  public A188688() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "010", "010", "010", true),
      1, 1, n -> new int[] {n, n}, true);
  }
}
