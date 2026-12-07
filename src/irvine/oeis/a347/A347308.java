package irvine.oeis.a347;

import irvine.oeis.RecordPositionSequence;

/**
 * A347308 Indices of records in A347113.
 * @author Gregory Morse
 */
public class A347308 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A347308() {
    super(1, new A347113(), 1, false);
  }
}
