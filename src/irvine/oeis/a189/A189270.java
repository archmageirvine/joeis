package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189270
 * @author Gregory Morse
 */
public class A189270 extends ArraySelector {

  /** Construct the sequence. */
  public A189270() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "", "001", "001", true),
      1, 1, n -> new int[] {8, n}, true);
  }
}
