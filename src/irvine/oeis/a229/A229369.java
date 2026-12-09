package irvine.oeis.a229;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229369 Number of nX5 0..2 arrays avoiding 11 horizontally, 22 vertically and 00 antidiagonally.
 * @author Gregory Morse
 */
public class A229369 extends ArraySelector {

  /** Construct the sequence. */
  public A229369() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 2, "11", "22", "", "00"), 1, n -> new int[] {n, 5});
  }
}
