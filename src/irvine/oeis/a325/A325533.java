package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325533 Difference sequence of A325443.
 * @author Gregory Morse
 */
public class A325533 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325533() {
    super(1, new A325443());
  }
}
