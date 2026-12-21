package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325532 Difference sequence of A325442.
 * @author Gregory Morse
 */
public class A325532 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325532() {
    super(1, new A325442());
  }
}
