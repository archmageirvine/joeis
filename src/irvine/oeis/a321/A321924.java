package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321924
 * @author Gregory Morse
 */
public class A321924 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321924() {
    super(Basis.SCHUR, Basis.MONOMIAL, false);
  }
}
