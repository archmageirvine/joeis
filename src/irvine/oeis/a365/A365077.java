package irvine.oeis.a365;

import irvine.oeis.a363.A363679;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A365077 Continued fraction of A363679 (sum of reciprocals of triangular polygorials).
 * @author Gregory Morse
 */
public class A365077 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A365077() {
    super(0, new A363679().getCR());
  }
}
