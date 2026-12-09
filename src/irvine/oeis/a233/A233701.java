package irvine.oeis.a233;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A233701 Number of (n+2)X(1+2) 0..3 arrays with no increasing sequence of length 3 horizontally, vertically, diagonally downwards or antidiagonally downwards.
 * @author Gregory Morse
 */
public class A233701 extends ArraySelector {

  /** Construct the sequence. */
  public A233701() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "012 013 023 123", "012 013 023 123", "012 013 023 123", "012 013 023 123"), 1, n -> new int[] {n + 2, 3});
  }
}
