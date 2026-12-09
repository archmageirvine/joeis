package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233623 Number of (5+2)X(n+2) 0..2 arrays with no increasing sequence of length 3 horizontally or diagonally downwards.
 * @author Gregory Morse
 */
public class A233623 extends ArraySelector {

  /** Construct the sequence. */
  public A233623() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "", "012", "", true), 1, n -> new int[] {7, n + 2});
  }
}
