package irvine.oeis.a207;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A207275 Number of n X n 0..3 arrays avoiding the patterns z z+1 z or z z-1 z in any row, column, diagonal or antidiagonal.
 * @author Gregory Morse
 */
public class A207275 extends ArraySelector {

  /** Construct the sequence. */
  public A207275() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "ADHV", new int[] {-1, 0}, new int[] {1, 0}), 1, n -> new int[] {n, n});
  }
}
