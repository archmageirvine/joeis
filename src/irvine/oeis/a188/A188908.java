package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188908 Number of nX7 binary arrays without the pattern 0 1 0 diagonally or antidiagonally.
 * @author Gregory Morse
 */
public class A188908 extends ArraySelector {

  /** Construct the sequence. */
  public A188908() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "", "010", "010", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
