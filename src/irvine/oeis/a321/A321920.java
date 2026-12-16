package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321920 Tetrangle where T(n,H(u),H(v)) is the coefficient of e(v) in s(u), where u and v are integer partitions of n, H is Heinz number, e is elementary symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321920 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321920() {
    super(Basis.SCHUR, Basis.ELEMENTARY, false);
  }
}
