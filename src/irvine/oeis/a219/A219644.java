package irvine.oeis.a219;

import irvine.oeis.DifferenceSequence;

/**
 * A219644 Run lengths in A219642.
 * @author Gregory Morse
 */
public class A219644 extends DifferenceSequence {

  /** Construct the sequence. */
  public A219644() {
    super(0, new A219643());
  }
}
