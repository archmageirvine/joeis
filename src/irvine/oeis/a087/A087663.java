package irvine.oeis.a087;

import irvine.oeis.RecordPositionSequence;

/**
 * A087663 Indices of records in A087666.
 * @author Sean A. Irvine
 */
public class A087663 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A087663() {
    super(1, 6, new A087666());
  }
}
