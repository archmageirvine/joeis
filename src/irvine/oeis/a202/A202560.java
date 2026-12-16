package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202560 T(n,k)=Number of nXk 0,1 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202560 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202560() {
    super(Rule.NONDECREASING, 1);
  }
}
