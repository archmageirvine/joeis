package irvine.oeis.a380;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a379.A379899;

/**
 * A380076 Indices of records in A379899.
 * @author Gregory Morse
 */
public class A380076 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A380076() {
    super(1, 1, new A379899());
  }
}
