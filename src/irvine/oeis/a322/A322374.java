package irvine.oeis.a322;

import irvine.oeis.RecordPositionSequence;

/**
 * A322374 Where records occur in A322373.
 * @author Gregory Morse
 */
public class A322374 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A322374() {
    super(1, 1, new A322373());
  }
}
