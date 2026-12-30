package irvine.oeis.a197;

import irvine.oeis.PartialSumSequence;

/**
 * A197567 Partial sums of A197566 (sum of n-th digit of Pi and n-th digit of the Golden Ratio).
 * @author Gregory Morse
 */
public class A197567 extends PartialSumSequence {

  /** Construct the sequence. */
  public A197567() {
    super(0, new A197566());
  }
}
