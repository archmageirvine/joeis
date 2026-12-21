package irvine.oeis.a194;

import irvine.oeis.InverseSequence;

/**
 * A194105 Inverse permutation of A194104; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194105 extends InverseSequence {

  /** Construct the sequence. */
  public A194105() {
    super(1, 1, new A194104(), 1);
  }
}
