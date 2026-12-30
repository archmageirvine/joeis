package irvine.oeis.a329;

import irvine.oeis.LyndonFactorSequence;
import irvine.oeis.a000.A000002;

/**
 * A329315 Irregular triangle read by rows where row n gives the sequence of lengths of components of the Lyndon factorization of the first n terms of A000002.
 * @author Gregory Morse
 */
public class A329315 extends LyndonFactorSequence {

  /** Construct the sequence. */
  public A329315() {
    super(1, new A000002(), false, false, Output.LENGTHS);
  }
}
