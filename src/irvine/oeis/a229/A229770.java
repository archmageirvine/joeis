package irvine.oeis.a229;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A229770 Number of n X n 0..2 arrays with rows in lexicographically nondecreasing order and columns in nonincreasing order.
 * @author Gregory Morse
 */
public class A229770 extends ArraySelector {

  /** Construct the sequence. */
  public A229770() {
    super(1, new LexicographicMistakeArray(3, 0, true), 1, n -> new int[] {n, n});
  }
}
