package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000002;

/**
 * A329362 Length of the co-Lyndon factorization of the first n terms of A000002.
 * @author Gregory Morse
 */
public class A329362 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329362() {
    super(0, new A000002(), false, true, Output.COUNT);
  }
}
