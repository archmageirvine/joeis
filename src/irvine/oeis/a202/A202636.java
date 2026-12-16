package irvine.oeis.a202;

import irvine.oeis.AdjacentLineSums;

/**
 * A202636 T(n,k)=Number of nXk 0..3 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A202636 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A202636() {
    super(Rule.UNEQUAL, 3);
  }
}
