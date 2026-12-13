package irvine.oeis.a251;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251115 Number of (n+1)X(2+1) 0..3 arrays with nondecreasing maximum of every two consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A251115 extends ArraySelector {

  /** Construct the sequence. */
  public A251115() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "100 200 201 210 211 300 301 302 310 311 312 320 321 322", "100 200 201 210 211 300 301 302 310 311 312 320 321 322", "", "", true),
      1, 1, n -> new int[] {n + 1, 3}, true);
  }
}
