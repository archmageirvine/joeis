package irvine.oeis.a250;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250616
 * @author Gregory Morse
 */
public class A250616 extends ArraySelector {

  /** Construct the sequence. */
  public A250616() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "100 200 201 210 211", "100 200 201 210 211", "", "", true),
      1, 1, n -> new int[] {n + 1, 5}, true);
  }
}
