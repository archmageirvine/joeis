package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325599 Difference sequence of A325597.
 * @author Gregory Morse
 */
public class A325599 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325599() {
    super(1, new A325597());
  }
}
