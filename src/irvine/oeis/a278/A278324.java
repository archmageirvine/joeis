package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278324 Number of nX7 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278324 extends ArraySelector {

  /** Construct the sequence. */
  public A278324() {
    super(1, new LexicographicMistakeArray(2, 2, false), 1, n -> new int[] {n, 7});
  }
}
