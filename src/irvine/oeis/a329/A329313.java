package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329313 Length of the Lyndon factorization of the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A329313 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329313() {
    super(0, 0, false, true, false, Output.COUNT);
  }
}
