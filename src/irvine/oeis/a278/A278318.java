package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278318 Number of n X n 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly two mistakes.
 * @author Gregory Morse
 */
public class A278318 extends ArraySelector {

  /** Construct the sequence. */
  public A278318() {
    super(1, new LexicographicMistakeArray(2, 2, false), 1, n -> new int[] {n, n});
  }
}
