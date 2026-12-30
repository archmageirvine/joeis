package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329359 Irregular triangle read by rows where row n gives the lengths of the factors in the co-Lyndon factorization of the binary expansion of n.
 * @author Gregory Morse
 */
public class A329359 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329359() {
    super(1, 1, false, false, true, Output.LENGTHS);
  }
}
