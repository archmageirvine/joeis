package irvine.oeis.a342;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a116.A116489;

/**
 * A342868 Positions of records in A116489.
 * @author Gregory Morse
 */
public class A342868 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A342868() {
    super(1, new A116489(), 1, false);
  }
}
