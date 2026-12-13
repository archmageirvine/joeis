package irvine.oeis.a219;

import irvine.oeis.PartialSumSequence;

/**
 * A219646 Partial sums of A219642.
 * @author Gregory Morse
 */
public class A219646 extends PartialSumSequence {

  /** Construct the sequence. */
  public A219646() {
    super(0, new A219642());
  }
}
