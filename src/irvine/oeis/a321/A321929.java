package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321929 Tetrangle where T(n,H(u),H(v)) is the coefficient of f(v) in s(u), where u and v are integer partitions of n, H is Heinz number, f is forgotten symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321929 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321929() {
    super(Basis.SCHUR, Basis.FORGOTTEN, false);
  }
}
