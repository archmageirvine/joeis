package irvine.oeis.a347;

import irvine.oeis.RecordPositionSequence;

/**
 * A347757 Indices of local minima in A347113.
 * @author Gregory Morse
 */
public class A347757 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A347757() {
    super(1, new A347755().skip(), 1, false);
  }
}
