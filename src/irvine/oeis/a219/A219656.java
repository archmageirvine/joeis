package irvine.oeis.a219;

import irvine.oeis.PartialSumSequence;

/**
 * A219656 Partial sums of A219652.
 * @author Gregory Morse
 */
public class A219656 extends PartialSumSequence {
  /** Construct the sequence. */
  public A219656() {
    super(0, new A219652());
  }
}
