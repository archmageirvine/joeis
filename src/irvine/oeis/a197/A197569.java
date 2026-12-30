package irvine.oeis.a197;

import irvine.oeis.PartialSumSequence;

/**
 * A197569 Partial sums of A197568 (product of n-th digit of Pi and n-th digit of the Golden Ratio).
 * @author Gregory Morse
 */
public class A197569 extends PartialSumSequence {

  /** Construct the sequence. */
  public A197569() {
    super(0, new A197568());
  }
}
