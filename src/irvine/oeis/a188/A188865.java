package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188865 Number of n X 8 binary arrays without the pattern 0 1 diagonally, vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A188865 extends ArraySelector {

  /** Construct the sequence. */
  public A188865() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "01", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
