package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321920
 * @author Gregory Morse
 */
public class A321920 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321920() {
    super(Basis.SCHUR, Basis.ELEMENTARY, false);
  }
}
