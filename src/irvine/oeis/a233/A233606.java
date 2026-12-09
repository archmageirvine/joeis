package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233606 Number of (4+2)X(n+2) 0..2 arrays with no increasing sequence of length 3 horizontally, vertically or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A233606 extends ArraySelector {

  /** Construct the sequence. */
  public A233606() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "012", "", "012"), 1, n -> new int[] {6, n + 2});
  }
}
