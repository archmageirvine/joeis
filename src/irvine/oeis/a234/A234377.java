package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234377 Number of (n+2) X (4+2) 0..2 arrays with no increasing sequence of length 3 vertically, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234377 extends ArraySelector {

  /** Construct the sequence. */
  public A234377() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "", "012", "012", "012"), 1, n -> new int[] {n + 2, 6});
  }
}
