package irvine.oeis.a342;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a116.A116488;

/**
 * A342869 Positions of records in A116488.
 * @author Gregory Morse
 */
public class A342869 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A342869() {
    super(1, new A116488(), 1, false);
  }
}
