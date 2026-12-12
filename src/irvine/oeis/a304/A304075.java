package irvine.oeis.a304;

import irvine.oeis.PartialSumSequence;

/**
 * A304075 Partial sums of A304050.
 * @author Gregory Morse
 */
public class A304075 extends PartialSumSequence {

  /** Construct the sequence. */
  public A304075() {
    super(0, new A304050());
  }
}
