package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321922
 * @author Gregory Morse
 */
public class A321922 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321922() {
    super(Basis.SCHUR, Basis.COMPLETE, false);
  }
}
