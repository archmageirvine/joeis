package irvine.oeis.a087;

import irvine.oeis.RecordPositionSequence;

/**
 * A087668 Indices of records in A087664.
 * @author Sean A. Irvine
 */
public class A087668 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A087668() {
    super(1, 8, new A087664());
  }
}
