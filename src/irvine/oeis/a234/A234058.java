package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234058 Number of (4+2)X(n+2) 0..2 arrays with no increasing sequence of length 3 horizontally, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234058 extends ArraySelector {

  /** Construct the sequence. */
  public A234058() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "", "012", "012"), 1, n -> new int[] {6, n + 2});
  }
}
