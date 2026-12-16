package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321930 Tetrangle where T(n,H(u),H(v)) is the coefficient of s(v) in f(u), where u and v are integer partitions of n, H is Heinz number, f is forgotten symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321930 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321930() {
    super(Basis.FORGOTTEN, Basis.SCHUR, false);
  }
}
