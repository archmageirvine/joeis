package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329314 Irregular triangle read by rows where row n gives the lengths of the components in the Lyndon factorization of the binary expansion of n.
 * @author Gregory Morse
 */
public class A329314 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329314() {
    super(0, 1, false, false, false, Output.LENGTHS);
  }
}
