package irvine.oeis.a304;

import irvine.oeis.InverseSequence;

/**
 * A304882 Inverse permutation to A304881.
 * @author Gregory Morse
 */
public class A304882 extends InverseSequence {

  /** Construct the sequence. */
  public A304882() {
    super(1, 1, new A304881());
  }
}
