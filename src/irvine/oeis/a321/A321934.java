package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321934 Tetrangle where T(n,H(u),H(v)) is the coefficient of p(v) in F(u), where u and v are integer partitions of n, H is Heinz number, p is power sum symmetric functions, and F is augmented forgotten symmetric functions.
 * @author Gregory Morse
 */
public class A321934 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321934() {
    super(Basis.FORGOTTEN, Basis.POWER, true);
  }
}
