package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325494 Difference sequence of A325419.
 * @author Gregory Morse
 */
public class A325494 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325494() {
    super(1, new A325419());
  }
}
