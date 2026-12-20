package irvine.oeis.a278;

import irvine.oeis.RecordPositionSequence;
import irvine.oeis.a039.A039951;

/**
 * A278611 Bases b &gt; 1 that set a new record for the size of the smallest base-b Wieferich prime.
 * @author Georg Fischer
 */
public class A278611 extends RecordPositionSequence {

  /** Construct the sequence. */
  public A278611() {
    super(1, 2, new A039951().skip());
  }
}
