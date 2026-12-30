package irvine.oeis.a218;

import irvine.oeis.PartialSumSequence;

/**
 * A218789 Partial sums of A218618.
 * @author Gregory Morse
 */
public class A218789 extends PartialSumSequence {

  /** Construct the sequence. */
  public A218789() {
    super(0, new A218618());
  }
}
