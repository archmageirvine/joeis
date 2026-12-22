package irvine.oeis.a194;

import irvine.oeis.InverseSequence;

/**
 * A194012 Inverse permutation of A194011; every positive integer occurs exactly once.
 * @author Gregory Morse
 */
public class A194012 extends InverseSequence {

  /** Construct the sequence. */
  public A194012() {
    super(1, 1, new A194011(), 1);
  }
}
