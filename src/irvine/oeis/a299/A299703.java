package irvine.oeis.a299;

import irvine.oeis.InverseSequence;

/**
 * A299703 Inverse permutation to A299441.
 * @author Gregory Morse
 */
public class A299703 extends InverseSequence {

  /** Construct the sequence. */
  public A299703() {
    super(1, 1, new A299441());
  }
}
