package irvine.oeis.a001;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A001994 Expansion of 1/((1-x)*(1-x^2)^2*(1-x^3)*(1-x^4)*(1-x^5)).
 * @author Sean A. Irvine
 */
public class A001994 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A001994() {
    super(new long[] {1},
      new long[] {1, -1, -2, 1, 1, 1, 1, 0, -2, -2, 0, 1, 1, 1, 1, -2, -1, 1});
  }
}
