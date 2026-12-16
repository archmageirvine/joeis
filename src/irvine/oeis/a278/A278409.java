package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278409 Number of n X 3 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278409 extends ArraySelector {

  /** Construct the sequence. */
  public A278409() {
    super(1, new LexicographicMistakeArray(3, 2, false), 1, n -> new int[] {n, 3});
  }
}
