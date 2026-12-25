package irvine.oeis.a174;

import irvine.oeis.PartialSumSequence;
import irvine.oeis.a156.A156681;

/**
 * A174999 Partial sums of A156681.
 * @author Gregory Morse
 */
public class A174999 extends PartialSumSequence {

  /** Construct the sequence. */
  public A174999() {
    super(1, new A156681());
  }
}
