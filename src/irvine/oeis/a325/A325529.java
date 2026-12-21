package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325529 Difference sequence of A325465.
 * @author Gregory Morse
 */
public class A325529 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325529() {
    super(1, new A325465());
  }
}
