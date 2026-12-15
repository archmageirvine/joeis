package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321925
 * @author Gregory Morse
 */
public class A321925 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321925() {
    super(Basis.MONOMIAL, Basis.SCHUR, false);
  }
}
