package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321912 Tetrangle where T(n,H(u),H(v)) is the coefficient of m(v) in e(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321912 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321912() {
    super(Basis.ELEMENTARY, Basis.MONOMIAL, false);
  }
}
