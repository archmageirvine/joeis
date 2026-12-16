package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278378 Number of n X n 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278378 extends ArraySelector {

  /** Construct the sequence. */
  public A278378() {
    super(1, new LexicographicMistakeArray(2, 3, false), 1, n -> new int[] {n, n});
  }
}
