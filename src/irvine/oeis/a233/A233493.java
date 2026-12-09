package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233493 Number of (n+2) X (4+2) 0..2 arrays with no increasing sequence of length 3 horizontally or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A233493 extends ArraySelector {

  /** Construct the sequence. */
  public A233493() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "", "", "012"), 1, n -> new int[] {n + 2, 6});
  }
}
