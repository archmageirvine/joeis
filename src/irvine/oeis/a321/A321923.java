package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321923 Tetrangle where T(n,H(u),H(v)) is the coefficient of s(v) in h(u), where u and v are integer partitions of n, H is Heinz number, s is Schur functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321923 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321923() {
    super(Basis.COMPLETE, Basis.SCHUR, false);
  }
}
