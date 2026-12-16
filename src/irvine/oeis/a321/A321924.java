package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321924 Tetrangle where T(n,H(u),H(v)) is the coefficient of m(v) in s(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321924 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321924() {
    super(Basis.SCHUR, Basis.MONOMIAL, false);
  }
}
