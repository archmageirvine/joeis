package irvine.oeis.a276;

import irvine.oeis.PartialSumSequence;

/**
 * A276952 Partial sums of A276950.
 * @author Gregory Morse
 */
public class A276952 extends PartialSumSequence {

  /** Construct the sequence. */
  public A276952() {
    super(0, new A276950());
  }
}
