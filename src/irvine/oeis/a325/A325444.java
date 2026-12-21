package irvine.oeis.a325;

import irvine.oeis.DifferenceSequence;

/**
 * A325444 Difference sequence of A325417.
 * @author Gregory Morse
 */
public class A325444 extends DifferenceSequence {

  /** Construct the sequence. */
  public A325444() {
    super(1, new A325417());
  }
}
