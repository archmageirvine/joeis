package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321931
 * @author Gregory Morse
 */
public class A321931 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321931() {
    super(Basis.MONOMIAL, Basis.POWER, true);
  }
}
