package irvine.oeis.a402;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a398.A398764;

/**
 * A402511 Indices of records in A398764.
 * @author Sean A. Irvine
 */
public class A402511 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A402511() {
    super(1, 0, new A398764());
  }
}
