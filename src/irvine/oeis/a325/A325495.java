package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325495 Difference sequence of A325420.
 * @author Gregory Morse
 */
public class A325495 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325495() {
    super(1, new A325420());
  }
}
