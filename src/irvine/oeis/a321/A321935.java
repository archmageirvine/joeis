package irvine.oeis.a321;

import irvine.oeis.SymmetricFunctionTransition;

/**
 * A321935
 * @author Gregory Morse
 */
public class A321935 extends SymmetricFunctionTransition {

  /** Construct the sequence. */
  public A321935() {
    super(Basis.SCHUR, Basis.POWER, true);
  }
}
