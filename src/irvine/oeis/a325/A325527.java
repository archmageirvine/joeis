package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325527 Difference sequence of A325463.
 * @author Gregory Morse
 */
public class A325527 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325527() {
    super(1, new A325463());
  }
}
