package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189611
 * @author Gregory Morse
 */
public class A189611 extends ArraySelector {

  /** Construct the sequence. */
  public A189611() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "010", "010", true),
      1, 1, n -> new int[] {n, n}, true);
  }
}
