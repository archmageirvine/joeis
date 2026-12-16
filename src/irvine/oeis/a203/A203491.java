package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;

/**
 * A203491 T(n,k)=Number of nXk 0..2 arrays with row sums equal and column sums unequal to adjacent columns.
 * @author Gregory Morse
 */
public class A203491 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A203491() {
    super(Rule.EQUAL_ROWS, 2);
  }
}
