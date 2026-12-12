package irvine.oeis.a251;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A251116
 * @author Gregory Morse
 */
public class A251116 extends ArraySelector {

  /** Construct the sequence. */
  public A251116() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 3, "100 200 201 210 211 300 301 302 310 311 312 320 321 322", "100 200 201 210 211 300 301 302 310 311 312 320 321 322", "", "", true),
      1, 1, n -> new int[] {n + 1, 4}, true);
  }
}
