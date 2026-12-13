package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188756 Number of n X n binary arrays without the pattern 0 0 1 vertically or horizontally.
 * @author Gregory Morse
 */
public class A188756 extends ArraySelector {

  /** Construct the sequence. */
  public A188756() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "001", "", "", true),
      1, 1, n -> new int[] {n, n}, true);
  }
}
