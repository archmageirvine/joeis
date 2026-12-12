package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189613
 * @author Gregory Morse
 */
public class A189613 extends ArraySelector {

  /** Construct the sequence. */
  public A189613() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "010", "010", true),
      1, 1, n -> new int[] {n, 5}, true);
  }
}
