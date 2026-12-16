package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278432 Number of nX4 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278432 extends ArraySelector {

  /** Construct the sequence. */
  public A278432() {
    super(1, new LexicographicMistakeArray(4, 1, false), 1, n -> new int[] {n, 4});
  }
}
