package irvine.oeis.a118;

import irvine.oeis.InverseSequence;

/**
 * A118810 Inverse permutation to sequence A118809.
 * @author Gregory Morse
 */
public class A118810 extends InverseSequence {

  /** Construct the sequence. */
  public A118810() {
    super(1, 1, new A118809());
  }
}
