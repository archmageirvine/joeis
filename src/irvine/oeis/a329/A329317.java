package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000002;

/**
 * A329317 Length of the Lyndon factorization of the reversed first n terms of A000002.
 * @author Gregory Morse
 */
public class A329317 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329317() {
    super(1, new A000002(), true, false, Output.COUNT);
  }
}
