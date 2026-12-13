package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189258 Number of n X 3 binary arrays without the pattern 0 0 1 diagonally, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A189258 extends ArraySelector {

  /** Construct the sequence. */
  public A189258() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "", "001", "001", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
