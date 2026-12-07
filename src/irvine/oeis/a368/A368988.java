package irvine.oeis.a368;

import irvine.oeis.RecordPositionSequence;

/**
 * A368988 Positions of records in A368698.
 * @author Gregory Morse
 */
public class A368988 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A368988() {
    super(1, 0, new A368698());
  }
}
