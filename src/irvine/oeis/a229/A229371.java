package irvine.oeis.a229;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229371 Number of n X 7 0..2 arrays avoiding 11 horizontally, 22 vertically and 00 antidiagonally.
 * @author Gregory Morse
 */
public class A229371 extends ArraySelector {

  /** Construct the sequence. */
  public A229371() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 2, "11", "22", "", "00"), 1, n -> new int[] {n, 7});
  }
}
