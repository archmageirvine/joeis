package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321917 Tetrangle where T(n,H(u),H(v)) is the coefficient of m(v) in p(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321917 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321917() {
    super(Basis.POWER, Basis.MONOMIAL, false);
  }
}
