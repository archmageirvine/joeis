package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207210 Number of 4Xn 0..2 arrays avoiding the pattern z-1 z-1 z in any row, column, nw-to-se diagonal or ne-to- sw antidiagonal.
 * @author Gregory Morse
 */
public class A207210 extends ArraySelector {

  /** Construct the sequence. */
  public A207210() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, "ADHV", new int[] {0, 1}), 1, n -> new int[] {4, n});
  }
}
