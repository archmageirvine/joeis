package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278383 Number of nX6 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278383 extends ArraySelector {

  /** Construct the sequence. */
  public A278383() {
    super(1, new LexicographicMistakeArray(2, 3, false), 1, n -> new int[] {n, 6});
  }
}
