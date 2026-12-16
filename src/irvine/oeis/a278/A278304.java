package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278304 Number of nX3 0..2 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278304 extends ArraySelector {

  /** Construct the sequence. */
  public A278304() {
    super(1, new LexicographicMistakeArray(3, 1, false), 1, n -> new int[] {n, 3});
  }
}
