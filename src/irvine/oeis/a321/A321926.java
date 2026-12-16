package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321926 Tetrangle where T(n,H(u),H(v)) is the coefficient of s(v) in p(u), where u and v are integer partitions of n, H is Heinz number, s is Schur functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321926 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321926() {
    super(Basis.POWER, Basis.SCHUR, false);
  }
}
