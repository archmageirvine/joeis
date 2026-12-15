package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321923
 * @author Gregory Morse
 */
public class A321923 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321923() {
    super(Basis.COMPLETE, Basis.SCHUR, false);
  }
}
