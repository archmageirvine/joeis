package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278629 Number of nX3 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278629 extends ArraySelector {

  /** Construct the sequence. */
  public A278629() {
    super(1, new LexicographicMistakeArray(3, 2, true), 1, n -> new int[] {n, 3});
  }
}
