package irvine.oeis.a278;

import irvine.oeis.LexicographicMistakeArray;
import irvine.oeis.triangle.ArraySelector;

/**
 * A278722 Number of nX3 0..3 arrays with rows in nondecreasing lexicographic order and columns in nonincreasing lexicographic order.
 * @author Gregory Morse
 */
public class A278722 extends ArraySelector {

  /** Construct the sequence. */
  public A278722() {
    super(1, new LexicographicMistakeArray(4, 0, true), 1, n -> new int[] {n, 3});
  }
}
