package irvine.oeis.a250;

import irvine.oeis.TranslatedPatternArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A250615 Number of (n+1)X(3+1) 0..2 arrays with nondecreasing maximum of every two consecutive values in every row and column.
 * @author Gregory Morse
 */
public class A250615 extends ArraySelector {

  /** Construct the sequence. */
  public A250615() {
    super(1, new TranslatedPatternArray(1, 1, 1, 3, 3, "100 200 201 210 211", "100 200 201 210 211", "", "", true),
      1, 1, n -> new int[] {n + 1, 4}, true);
  }
}
