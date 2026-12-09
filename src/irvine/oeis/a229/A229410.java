package irvine.oeis.a229;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229410 Number of nX6 0..3 arrays avoiding 11 horizontally, 22 vertically, 33 antidiagonally and 00 diagonally.
 * @author Gregory Morse
 */
public class A229410 extends ArraySelector {

  /** Construct the sequence. */
  public A229410() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, 2, "11", "22", "00", "33"), 1, n -> new int[] {n, 6});
  }
}
