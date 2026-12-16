package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321916 Tetrangle where T(n,H(u),H(v)) is the coefficient of e(v) in h(u), where u and v are integer partitions of n, H is Heinz number, e is elementary symmetric functions, and h is homogeneous symmetric functions.
 * @author Gregory Morse
 */
public class A321916 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321916() {
    super(Basis.COMPLETE, Basis.ELEMENTARY, false);
  }
}
