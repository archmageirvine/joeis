package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000002;

/**
 * A329316 Irregular triangle read by rows where row n gives the sequence of lengths of components of the Lyndon factorization of the reversed first n terms of A000002.
 * @author Gregory Morse
 */
public class A329316 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329316() {
    super(0, new A000002(), true, false, Output.LENGTHS);
  }
}
