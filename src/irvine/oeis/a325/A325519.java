package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325519 Difference sequence of A325426.
 * @author Gregory Morse
 */
public class A325519 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325519() {
    super(1, new A325426());
  }
}
