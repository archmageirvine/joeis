package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189190
 * @author Gregory Morse
 */
public class A189190 extends ArraySelector {

  /** Construct the sequence. */
  public A189190() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "001", "", "001", true),
      1, 1, n -> new int[] {n, 3}, true);
  }
}
