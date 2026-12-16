package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278433 Number of nX5 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278433 extends ArraySelector {

  /** Construct the sequence. */
  public A278433() {
    super(1, new LexicographicMistakeArray(4, 1, false), 1, n -> new int[] {n, 5});
  }
}
