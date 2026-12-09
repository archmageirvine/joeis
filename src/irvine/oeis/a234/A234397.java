package irvine.oeis.a234;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A234397 Number of (4+2) X (n+2) 0..3 arrays with no increasing sequence of length 3 vertically, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A234397 extends ArraySelector {

  /** Construct the sequence. */
  public A234397() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "", "012 013 023 123", "012 013 023 123", "012 013 023 123", true), 1, n -> new int[] {6, n + 2});
  }
}
