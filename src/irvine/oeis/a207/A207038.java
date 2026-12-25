package irvine.oeis.a207;

import irvine.oeis.PartialSumSequence;

/**
 * A207038 Partial sums of A207034.
 * @author Gregory Morse
 */
public class A207038 extends PartialSumSequence {
  /** Construct the sequence. */
  public A207038() {
    super(1, new A207034());
  }
}
