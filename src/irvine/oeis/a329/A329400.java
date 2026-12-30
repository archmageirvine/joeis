package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;

/**
 * A329400 Length of the co-Lyndon factorization of the binary expansion of n with the most significant (first) digit removed.
 * @author Gregory Morse
 */
public class A329400 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329400() {
    super(1, 1, true, false, true, Output.COUNT);
  }
}
