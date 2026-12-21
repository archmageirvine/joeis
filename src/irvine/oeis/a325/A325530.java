package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325530 Difference sequence of A325440.
 * @author Gregory Morse
 */
public class A325530 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325530() {
    super(1, new A325440());
  }
}
