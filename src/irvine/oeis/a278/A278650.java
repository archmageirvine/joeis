package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278650 Number of nX2 0..2 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order, but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278650 extends ArraySelector {

  /** Construct the sequence. */
  public A278650() {
    super(1, new LexicographicMistakeArray(3, 3, true), 1, n -> new int[] {n, 2});
  }
}
