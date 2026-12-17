package irvine.oeis.a003;

import irvine.oeis.recur.GeneratingFunctionSequence;

/**
 * A003230 Expansion of 1/((1-x)*(1-2*x)*(1-x-2*x^3)).
 * @author Sean A. Irvine
 */
public class A003230 extends GeneratingFunctionSequence {

  /** Construct the sequence. */
  public A003230() {
    super(new long[] {1},
      new long[] {1, -4, 5, -4, 6, -4});
  }
}
