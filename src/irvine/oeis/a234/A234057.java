package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234057 Number of (3+2) X (n+2) 0..2 arrays with no increasing sequence of length 3 horizontally, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234057 extends ArraySelector {

  /** Construct the sequence. */
  public A234057() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "012", "", "012", "012"), 1, n -> new int[] {5, n + 2});
  }
}
