package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325520 Difference sequence of A325427.
 * @author Gregory Morse
 */
public class A325520 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325520() {
    super(1, new A325427());
  }
}
