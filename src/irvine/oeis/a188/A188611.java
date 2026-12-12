package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188611
 * @author Gregory Morse
 */
public class A188611 extends ArraySelector {

  /** Construct the sequence. */
  public A188611() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "110", "110", "110", "110", true),
      1, 1, n -> new int[] {6, n}, true);
  }
}
