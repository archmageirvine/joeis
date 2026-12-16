package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321915 Tetrangle where T(n,H(u),H(v)) is the coefficient of h(v) in m(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321915 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321915() {
    super(Basis.MONOMIAL, Basis.COMPLETE, false);
  }
}
