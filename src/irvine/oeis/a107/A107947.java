package irvine.oeis.a107;

import irvine.oeis.PartialSumSequence;

/**
 * A107947 Partial sums of A107946.
 * @author Gregory Morse
 */
public class A107947 extends PartialSumSequence {

  /** Construct the sequence. */
  public A107947() {
    super(1, new A107946());
  }
}
