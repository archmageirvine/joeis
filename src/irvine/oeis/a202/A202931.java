package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202931 T(n,k)=Number of nXk 0..2 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202931 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202931() {
    super(Rule.UNEQUAL, 2);
  }
}
