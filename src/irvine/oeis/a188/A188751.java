package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188751
 * @author Gregory Morse
 */
public class A188751 extends ArraySelector {

  /** Construct the sequence. */
  public A188751() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "", "111", "111", "111", true),
      1, 1, n -> new int[] {6, n}, true);
  }
}
