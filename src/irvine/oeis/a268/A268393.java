package irvine.oeis.a268;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a267.A267107;

/**
 * A268393 Positions of records in permutation A267107.
 * @author Gregory Morse
 */
public class A268393 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A268393() {
    super(1, 1, new A267107());
  }
}
