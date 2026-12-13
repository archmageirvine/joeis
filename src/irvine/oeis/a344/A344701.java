package irvine.oeis.a344;

import irvine.oeis.RecordPositionSequence;

/**
 * A344701 Positions of records in A344698.
 * @author Gregory Morse
 */
public class A344701 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A344701() {
    super(1, new A344698(), 1, false);
  }
}
