package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234056 Number of (2+2)X(n+2) 0..2 arrays with no increasing sequence of length 3 horizontally, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234056 extends ArraySelector {

  /** Construct the sequence. */
  public A234056() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "", "012", "012"), 1, n -> new int[] {4, n + 2});
  }
}
