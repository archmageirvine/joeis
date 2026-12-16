package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321927 Tetrangle where T(n,H(u),H(v)) is the coefficient of m(v) in f(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and f is forgotten symmetric functions.
 * @author Gregory Morse
 */
public class A321927 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321927() {
    super(Basis.FORGOTTEN, Basis.MONOMIAL, false);
  }
}
