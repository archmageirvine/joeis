package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325522 Difference sequence of A325429.
 * @author Gregory Morse
 */
public class A325522 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325522() {
    super(1, new A325429());
  }
}
