package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321935 Tetrangle: T(n,H(u),H(v)) is the coefficient of p(v) in S(u), where u and v are integer partitions of n, H is Heinz number, p is the basis of power sum symmetric functions, and S is the basis of augmented Schur functions.
 * @author Gregory Morse
 */
public class A321935 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321935() {
    super(Basis.SCHUR, Basis.POWER, true);
  }
}
