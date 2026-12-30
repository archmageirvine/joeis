package irvine.oeis.a263;

import irvine.oeis.PartialSumSequence;

/**
 * A263252 Partial sums of A263250.
 * @author Gregory Morse
 */
public class A263252 extends PartialSumSequence {

  /** Construct the sequence. */
  public A263252() {
    super(0, new A263250());
  }
}
