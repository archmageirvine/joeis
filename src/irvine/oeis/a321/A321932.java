package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321932 Tetrangle where T(n,H(u),H(v)) is the coefficient of p(v) in e(u) * Product_i u_i!, where u and v are integer partitions of n, H is Heinz number, p is power sum symmetric functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321932 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321932() {
    super(Basis.ELEMENTARY, Basis.POWER, true);
  }
}
