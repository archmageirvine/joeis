package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321918 Tetrangle where T(n,H(u),H(v)) is the coefficient of e(v) in p(u), where u and v are integer partitions of n, H is Heinz number, e is elementary symmetric functions, and p is power sum symmetric functions.
 * @author Gregory Morse
 */
public class A321918 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321918() {
    super(Basis.POWER, Basis.ELEMENTARY, false);
  }
}
