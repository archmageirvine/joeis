package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207203 Number of nX3 0..2 arrays avoiding the pattern z-1 z-1 z in any row, column, nw-to-se diagonal or ne-to- sw antidiagonal.
 * @author Gregory Morse
 */
public class A207203 extends ArraySelector {

  /** Construct the sequence. */
  public A207203() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "ADHV", new int[] {0, 1}), 1, n -> new int[] {n, 3});
  }
}
