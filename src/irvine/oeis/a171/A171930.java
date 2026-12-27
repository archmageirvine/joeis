package irvine.oeis.a171;

import irvine.oeis.RecordPositionSequence;

/**
 * A171930 Records in A171922 (positions).
 * @author Gregory Morse
 */
public class A171930 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A171930() {
    super(1, 1, new A171922());
  }
}
