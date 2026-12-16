package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278380 Number of nX3 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278380 extends ArraySelector {

  /** Construct the sequence. */
  public A278380() {
    super(1, new LexicographicMistakeArray(2, 3, false), 1, n -> new int[] {n, 3});
  }
}
