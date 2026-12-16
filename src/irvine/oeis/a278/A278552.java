package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278552 Number of n X 6 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278552 extends ArraySelector {

  /** Construct the sequence. */
  public A278552() {
    super(1, new LexicographicMistakeArray(4, 2, false), 1, n -> new int[] {n, 6});
  }
}
