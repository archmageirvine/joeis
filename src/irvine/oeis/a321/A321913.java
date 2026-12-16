package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321913 Tetrangle where T(n,H(u),H(v)) is the coefficient of m(v) in h(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321913 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321913() {
    super(Basis.COMPLETE, Basis.MONOMIAL, false);
  }
}
