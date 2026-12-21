package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325518 Difference sequence of A325425.
 * @author Gregory Morse
 */
public class A325518 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325518() {
    super(1, new A325425());
  }
}
