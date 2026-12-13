package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189191 Number of nX4 binary arrays without the pattern 0 0 1 vertically or antidiagonally.
 * @author Gregory Morse
 */
public class A189191 extends ArraySelector {

  /** Construct the sequence. */
  public A189191() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "001", "", "001", true),
      1, 1, n -> new int[] {n, 4}, true);
  }
}
