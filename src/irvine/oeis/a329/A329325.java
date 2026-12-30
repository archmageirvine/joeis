package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329325 Irregular triangle read by rows where row n gives the lengths of the components in the Lyndon factorization of the binary expansion of n with first digit removed.
 * @author Gregory Morse
 */
public class A329325 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329325() {
    super(1, 1, true, false, false, Output.LENGTHS);
  }
}
