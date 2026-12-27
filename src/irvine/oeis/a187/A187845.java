package irvine.oeis.a187;

import irvine.oeis.PartialSumSequence;

/**
 * A187845 Partial sums of A187844.
 * @author Gregory Morse
 */
public class A187845 extends PartialSumSequence {

  /** Construct the sequence. */
  public A187845() {
    super(0, new A187844());
  }
}
