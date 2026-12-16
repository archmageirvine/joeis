package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;

/**
 * A203031 T(n,k)=Number of nXk 0..3 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A203031 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A203031() {
    super(Rule.EQUAL_ROWS, 3);
  }
}
