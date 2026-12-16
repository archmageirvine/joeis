package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229771 Number of n X n 0..3 arrays with rows in lexicographically nondecreasing order and columns in nonincreasing order.
 * @author Gregory Morse
 */
public class A229771 extends ArraySelector {

  /** Construct the sequence. */
  public A229771() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, n});
  }
}
