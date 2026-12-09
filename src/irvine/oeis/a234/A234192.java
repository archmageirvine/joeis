package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234192 Number of (n+2)X(2+2) 0..3 arrays with no increasing sequence of length 3 horizontally, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234192 extends ArraySelector {

  /** Construct the sequence. */
  public A234192() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "012 013 023 123", "", "012 013 023 123", "012 013 023 123"), 1, n -> new int[] {n + 2, 4});
  }
}
