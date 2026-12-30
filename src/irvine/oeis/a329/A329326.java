package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329326 Length of the co-Lyndon factorization of the reversed binary expansion of n.
 * @author Gregory Morse
 */
public class A329326 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329326() {
    super(1, 1, false, true, true, Output.COUNT);
  }
}
