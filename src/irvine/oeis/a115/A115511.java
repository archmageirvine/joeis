package irvine.oeis.a115;

import irvine.oeis.InverseSequence;

/**
 * A115511 Inverse permutation to sequence A115510.
 * @author Gregory Morse
 */
public class A115511 extends InverseSequence {

  /** Construct the sequence. */
  public A115511() {
    super(1, 1, new A115510());
  }
}
