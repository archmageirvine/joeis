package irvine.oeis.a188;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A188692
 * @author Gregory Morse
 */
public class A188692 extends ArraySelector {

  /** Construct the sequence. */
  public A188692() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "010", "010", "010", true),
      1, 1, n -> new int[] {n, 6}, true);
  }
}
