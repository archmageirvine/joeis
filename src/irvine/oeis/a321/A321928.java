package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321928 Tetrangle where T(n,H(u),H(v)) is the coefficient of f(v) in p(u), where u and v are integer partitions of n, H is Heinz number, f is forgotten symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321928 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321928() {
    super(Basis.POWER, Basis.FORGOTTEN, false);
  }
}
