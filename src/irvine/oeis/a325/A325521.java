package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325521 Difference sequence of A325428.
 * @author Gregory Morse
 */
public class A325521 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325521() {
    super(1, new A325428());
  }
}
