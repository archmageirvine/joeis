package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329312 Length of the co-Lyndon factorization of the binary expansion of n.
 * @author Gregory Morse
 */
public class A329312 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329312() {
    super(1, 1, false, false, true, Output.COUNT);
  }
}
