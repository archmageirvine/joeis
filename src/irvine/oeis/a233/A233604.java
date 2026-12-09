package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233604 Number of (2+2)X(n+2) 0..2 arrays with no increasing sequence of length 3 horizontally, vertically or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A233604 extends ArraySelector {

  /** Construct the sequence. */
  public A233604() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "012", "", "012"), 1, n -> new int[] {4, n + 2});
  }
}
