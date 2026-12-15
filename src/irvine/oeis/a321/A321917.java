package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321917
 * @author Gregory Morse
 */
public class A321917 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321917() {
    super(Basis.POWER, Basis.MONOMIAL, false);
  }
}
