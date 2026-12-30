package irvine.oeis.a386;

import irvine.oeis.PartialSumSequence;

/**
 * A386687 Partial sums of A386369.
 * @author Gregory Morse
 */
public class A386687 extends PartialSumSequence {

  /** Construct the sequence. */
  public A386687() {
    super(1, new A386369());
  }
}
