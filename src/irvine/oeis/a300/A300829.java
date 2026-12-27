package irvine.oeis.a300;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a303.A303765;

/**
 * A300829 Positions of records in A303761 and in A303765; a(n) = A303766(A000225(n)).
 * @author Gregory Morse
 */
public class A300829 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A300829() {
    super(0, 0, new A303765());
  }
}
