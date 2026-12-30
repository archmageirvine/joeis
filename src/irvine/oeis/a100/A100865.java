package irvine.oeis.a100;

import irvine.oeis.RecordSequence;

/**
 * A100865 Records in the continued fraction expansion A100864.
 * @author Gregory Morse
 */
public class A100865 extends RecordSequence {

  /** Construct the sequence. */
  public A100865() {
    super(1, new A100864());
  }
}
