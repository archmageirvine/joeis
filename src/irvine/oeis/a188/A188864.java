package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188864
 * @author Gregory Morse
 */
public class A188864 extends ArraySelector {

  /** Construct the sequence. */
  public A188864() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 2, "", "01", "01", "01", true),
      1, 1, n -> new int[] {n, 7}, true);
  }
}
