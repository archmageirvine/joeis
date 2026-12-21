package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325523 Difference sequence of A325430.
 * @author Gregory Morse
 */
public class A325523 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325523() {
    super(1, new A325430());
  }
}
