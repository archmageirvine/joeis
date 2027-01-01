package irvine.oeis.a132;

import irvine.oeis.RecordPositionSequence;

/**
 * A132087 Where record values occur in A132085.
 * @author Gregory Morse
 */
public class A132087 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A132087() {
    super(1, 1, new A132085());
  }
}
