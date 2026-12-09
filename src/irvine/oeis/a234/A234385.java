package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234385 Number of (5+2) X (n+2) 0..2 arrays with no increasing sequence of length 3 vertically, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234385 extends ArraySelector {

  /** Construct the sequence. */
  public A234385() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "", "012", "012", "012", true), 1, n -> new int[] {7, n + 2});
  }
}
