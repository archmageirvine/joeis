package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278369 Number of nX5 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly three mistakes.
 * @author Gregory Morse
 */
public class A278369 extends ArraySelector {

  /** Construct the sequence. */
  public A278369() {
    super(1, new LexicographicMistakeArray(3, 3, false), 1, n -> new int[] {n, 5});
  }
}
