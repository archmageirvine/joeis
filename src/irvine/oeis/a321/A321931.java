package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321931 Tetrangle where T(n,H(u),H(v)) is the coefficient of p(v) in M(u), where u and v are integer partitions of n, H is Heinz number, p is power sum symmetric functions, and M is augmented monomial symmetric functions.
 * @author Gregory Morse
 */
public class A321931 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321931() {
    super(Basis.MONOMIAL, Basis.POWER, true);
  }
}
