package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325445 Difference sequence of A325418.
 * @author Gregory Morse
 */
public class A325445 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325445() {
    super(1, new A325418());
  }
}
