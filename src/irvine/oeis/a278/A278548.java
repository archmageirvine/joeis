package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278548 Number of nX2 0..3 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278548 extends ArraySelector {

  /** Construct the sequence. */
  public A278548() {
    super(1, new LexicographicMistakeArray(4, 2, false), 1, n -> new int[] {n, 2});
  }
}
