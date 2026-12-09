package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206952 Number of nX3 0..2 arrays avoiding the pattern z z+1 z in any row, column or nw-to-se diagonal.
 * @author Gregory Morse
 */
public class A206952 extends ArraySelector {

  /** Construct the sequence. */
  public A206952() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "DHV", new int[] {1, 0}), 1, n -> new int[] {n, 3});
  }
}
