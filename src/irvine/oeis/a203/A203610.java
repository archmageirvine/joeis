package irvine.oeis.a203;

import irvine.oeis.AdjacentLineSums;

/**
 * A203610 T(n,k)=Number of nXk 0,1 arrays with adjacent row and column sums unequal.
 * @author Gregory Morse
 */
public class A203610 extends AdjacentLineSums {

  /** Construct the sequence. */
  public A203610() {
    super(Rule.UNEQUAL, 1);
  }
}
