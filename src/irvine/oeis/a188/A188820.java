package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188820
 * @author Gregory Morse
 */
public class A188820 extends ArraySelector {

  /** Construct the sequence. */
  public A188820() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "", "01", "01", true),
      1, 1, n -> new int[] {n, 5}, true);
  }
}
