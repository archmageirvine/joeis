package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278308 Number of nX7 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278308 extends ArraySelector {

  /** Construct the sequence. */
  public A278308() {
    super(1, new LexicographicMistakeArray(3, 1, false), 1, n -> new int[] {n, 7});
  }
}
