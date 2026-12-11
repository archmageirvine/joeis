package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325497 Difference sequence of A325422.
 * @author Gregory Morse
 */
public class A325497 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325497() {
    super(1, new A325422());
  }
}
