package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188850 Number of nX8 binary arrays without the pattern 0 0 1 vertically, antidiagonally or horizontally.
 * @author Gregory Morse
 */
public class A188850 extends ArraySelector {

  /** Construct the sequence. */
  public A188850() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "001", "001", "", "001", true),
      1, 1, n -> new int[] {n, 8}, true);
  }
}
