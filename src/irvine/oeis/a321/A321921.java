package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321921 Tetrangle where T(n,H(u),H(v)) is the coefficient of s(v) in e(u), where u and v are integer partitions of n, H is Heinz number, s is Schur functions, and e is elementary symmetric functions.
 * @author Gregory Morse
 */
public class A321921 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321921() {
    super(Basis.ELEMENTARY, Basis.SCHUR, false);
  }
}
