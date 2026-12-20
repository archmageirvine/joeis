package irvine.oeis.a307;

import irvine.oeis.RecordSequence;
import irvine.oeis.a039.A039951;

/**
 * A307220 Record values in A039951.
 * @author Georg Fischer
 */
public class A307220 extends RecordSequence {

  /** Construct the sequence. */
  public A307220() {
    super(1, new A039951().skip());
  }
}
