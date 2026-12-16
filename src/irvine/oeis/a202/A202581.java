package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202581 T(n,k)=Number of nXk 0..3 arrays with the row and column sums nondecreasing.
 * @author Gregory Morse
 */
public class A202581 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202581() {
    super(Rule.NONDECREASING, 3);
  }
}
