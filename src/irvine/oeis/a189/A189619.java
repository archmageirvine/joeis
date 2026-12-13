package irvine.oeis.a189;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A189619
 * @author Gregory Morse
 */
public class A189619 extends ArraySelector {

  /** Construct the sequence. */
  public A189619() {
    super(1, new TranslatedPatternArray(1, 1, 1, 2, 3, "010", "", "010", "010", true),
      1, 1, n -> new int[] {4, n}, true);
  }
}
