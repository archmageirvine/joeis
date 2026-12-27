package irvine.oeis.a170;

import irvine.oeis.PartialSumSequence;

/**
 * A170828 Partial sums of A170827.
 * @author Gregory Morse
 */
public class A170828 extends PartialSumSequence {

  /** Construct the sequence. */
  public A170828() {
    super(0, new A170827());
  }
}
