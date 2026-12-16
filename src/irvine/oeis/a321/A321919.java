package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321919 Tetrangle where T(n,H(u),H(v)) is the coefficient of h(v) in p(u), where u and v are integer partitions of n, H is Heinz number, h is homogeneous symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321919 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321919() {
    super(Basis.POWER, Basis.COMPLETE, false);
  }
}
