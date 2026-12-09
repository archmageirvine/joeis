package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233478 Number of (n+2)X(4+2) 0..3 arrays with no increasing sequence of length 3 horizontally or vertically.
 * @author Gregory Morse
 */
public class A233478 extends ArraySelector {

  /** Construct the sequence. */
  public A233478() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "012 013 023 123", "012 013 023 123", "", ""), 1, n -> new int[] {n + 2, 6});
  }
}
