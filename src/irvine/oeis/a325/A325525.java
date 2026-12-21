package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325525 Difference sequence of A325432.
 * @author Gregory Morse
 */
public class A325525 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325525() {
    super(1, new A325432());
  }
}
