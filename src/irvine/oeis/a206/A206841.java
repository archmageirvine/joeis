package irvine.oeis.a206;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A206841 Number of 3 X n 0..3 arrays avoiding the pattern z-2 z-1 z in any row, column, nw-to-se diagonal or ne- to-sw antidiagonal.
 * @author Gregory Morse
 */
public class A206841 extends ArraySelector {

  /** Construct the sequence. */
  public A206841() {
    super(1, new TranslatedPatternArray(1, 1, 1, 4, "ADHV", new int[] {1, 2}), 1, n -> new int[] {3, n});
  }
}
