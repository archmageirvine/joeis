package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321921
 * @author Gregory Morse
 */
public class A321921 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321921() {
    super(Basis.ELEMENTARY, Basis.SCHUR, false);
  }
}
