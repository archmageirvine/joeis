package irvine.oeis.a255;

import irvine.oeis.InverseSequence;

/**
 * A255479 Inverse permutation to A255582.
 * @author Gregory Morse
 */
public class A255479 extends InverseSequence {

  /** Construct the sequence. */
  public A255479() {
    super(1, 1, new A255582());
  }
}
