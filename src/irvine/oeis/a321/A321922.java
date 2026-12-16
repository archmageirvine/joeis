package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321922 Tetrangle where T(n,H(u),H(v)) is the coefficient of h(v) in s(u), where u and v are integer partitions of n, H is Heinz number, h is homogeneous symmetric functions, and s is Schur functions.
 * @author Gregory Morse
 */
public class A321922 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321922() {
    super(Basis.SCHUR, Basis.COMPLETE, false);
  }
}
