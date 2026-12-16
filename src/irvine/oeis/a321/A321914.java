package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321914 Tetrangle where T(n,H(u),H(v)) is the coefficient of e(v) in m(u), where u and v are integer partitions of n, H is Heinz number, m is monomial symmetric functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321914 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321914() {
    super(Basis.MONOMIAL, Basis.ELEMENTARY, false);
  }
}
