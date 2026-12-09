package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206970 Number of nX4 0..3 arrays avoiding the pattern z-1 z-1 z in any row, column, nw-to-se diagonal or ne-to- sw antidiagonal.
 * @author Gregory Morse
 */
public class A206970 extends ArraySelector {

  /** Construct the sequence. */
  public A206970() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "ADHV", new int[] {0, 1}), 1, n -> new int[] {n, 4});
  }
}
