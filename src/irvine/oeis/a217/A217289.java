package irvine.oeis.a217;

import irvine.oeis.RecordPositionSequence;

/**
 * A217289 Where records occur in A217287.
 * @author Gregory Morse
 */
public class A217289 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A217289() {
    super(1, 1, new A217287());
  }
}
