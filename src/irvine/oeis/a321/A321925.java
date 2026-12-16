package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321925 Tetrangle where T(n,H(u),H(v)) is the coefficient of s(v) in m(u), where u and v are integer partitions of n, H is Heinz number, s is Schur functions, and m is monomial symmetric functions.
 * @author Gregory Morse
 */
public class A321925 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321925() {
    super(Basis.MONOMIAL, Basis.SCHUR, false);
  }
}
