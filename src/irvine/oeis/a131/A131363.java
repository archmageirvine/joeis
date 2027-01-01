package irvine.oeis.a131;

import irvine.oeis.RecordPositionSequence;

/**
 * A131363 Where record values occur in A131361.
 * @author Gregory Morse
 */
public class A131363 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A131363() {
    super(1, 0, new A131361());
  }
}
