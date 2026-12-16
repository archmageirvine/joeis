package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321933 Tetrangle where T(n,H(u),H(v)) is the coefficient of p(v) in h(u) * Product_i u_i!, where u and v are integer partitions of n, H is Heinz number, p is power sum symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321933 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321933() {
    super(Basis.COMPLETE, Basis.POWER, true);
  }
}
