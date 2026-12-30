package irvine.oeis.a107;

import irvine.oeis.PartialSumSequence;

/**
 * A107957 Partial sums of A107947.
 * @author Gregory Morse
 */
public class A107957 extends PartialSumSequence {

  /** Construct the sequence. */
  public A107957() {
    super(0, new A107947());
  }
}
