package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206793 Number of nX4 0..3 arrays avoiding the pattern z z+1 z in any row, column, diagonal or antidiagonal.
 * @author Gregory Morse
 */
public class A206793 extends ArraySelector {

  /** Construct the sequence. */
  public A206793() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "ADHV", new int[] {1, 0}), 1, n -> new int[] {n, 4});
  }
}
