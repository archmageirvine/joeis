package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278360 Number of nX5 0..1 arrays with rows and columns in lexicographic nondecreasing order but with exactly one mistake.
 * @author Gregory Morse
 */
public class A278360 extends ArraySelector {

  /** Construct the sequence. */
  public A278360() {
    super(1, new LexicographicMistakeArray(2, 1, false), 1, n -> new int[] {n, 5});
  }
}
