package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;
import irvine.oeis.AdjacentLineSums.Rule;
import irvine.oeis.triangle.ArraySelector;

/**
 * A202711 Number of n X n 0..1 arrays with row sums equal and no column sum equal to the previous.
 * @author Gregory Morse
 */
public class A202711 extends ArraySelector {

  /** Construct the sequence. */
  public A202711() {
    super(1, new AdjacentLineSums(Rule.EQUAL_ROWS, 1), 1, n -> new int[] {n, n});
  }
}
