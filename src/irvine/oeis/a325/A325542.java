package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325542 Difference sequence of A325540.
 * @author Gregory Morse
 */
public class A325542 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325542() {
    super(1, new A325540());
  }
}
