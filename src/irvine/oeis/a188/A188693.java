package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188693
 * @author Gregory Morse
 */
public class A188693 extends ArraySelector {

  /** Construct the sequence. */
  public A188693() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "010", "010", "010", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
