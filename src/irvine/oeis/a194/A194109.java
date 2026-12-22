package irvine.oeis.a194;

import irvine.oeis.InverseSequence;

/**
 * A194109 Inverse permutation of A194108; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194109 extends InverseSequence {

  /** Construct the sequence. */
  public A194109() {
    super(1, 1, new A194108(), 1);
  }
}
