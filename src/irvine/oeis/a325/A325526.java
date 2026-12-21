package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325526 Difference sequence of A325462.
 * @author Gregory Morse
 */
public class A325526 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325526() {
    super(1, new A325462());
  }
}
