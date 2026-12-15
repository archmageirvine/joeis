package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321926
 * @author Gregory Morse
 */
public class A321926 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321926() {
    super(Basis.POWER, Basis.SCHUR, false);
  }
}
