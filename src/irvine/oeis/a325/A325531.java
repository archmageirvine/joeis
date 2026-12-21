package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325531 Difference sequence of A325441.
 * @author Gregory Morse
 */
public class A325531 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325531() {
    super(1, new A325441());
  }
}
