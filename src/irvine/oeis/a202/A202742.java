package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202742 T(n,k) = Number of n X k 0..1 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A202742 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202742() {
    super(Rule.EQUAL_ROWS, 1);
  }
}
