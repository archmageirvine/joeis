package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263253 Partial sums of A263251.
 * @author Gregory Morse
 */
public class A263253 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263253() {
    super(0, new A263251());
  }
}
