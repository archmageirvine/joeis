package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;

/**
 * A203330 T(n,k)=Number of nXk 0..2 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A203330 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A203330() {
    super(Rule.NONDECREASING, 2);
  }
}
