package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206896 Number of nX4 0..3 arrays avoiding the pattern z-2 z-1 z in any row, column or nw-to-se diagonal.
 * @author Gregory Morse
 */
public class A206896 extends ArraySelector {

  /** Construct the sequence. */
  public A206896() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "DHV", new int[] {1, 2}), 1, n -> new int[] {n, 4});
  }
}
