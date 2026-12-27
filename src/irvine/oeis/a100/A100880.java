package irvine.oeis.a100;

import irvine.oeis.DifferenceSequence;

/**
 * A100880 First differences of A100787.
 * @author Gregory Morse
 */
public class A100880 extends DifferenceSequence {

  /** Construct the sequence. */
  public A100880() {
    super(1, new A100787());
  }
}
