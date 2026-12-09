package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234071 Number of (3+2)X(n+2) 0..3 arrays with no increasing sequence of length 3 horizontally or diagonally downwards.
 * @author Gregory Morse
 */
public class A234071 extends ArraySelector {

  /** Construct the sequence. */
  public A234071() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "012 013 023 123", "", "012 013 023 123", ""), 1, n -> new int[] {5, n + 2});
  }
}
