package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188862
 * @author Gregory Morse
 */
public class A188862 extends ArraySelector {

  /** Construct the sequence. */
  public A188862() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "01", true),
      1, 1, n -> new int[] {n, 5}, true);
  }
}
