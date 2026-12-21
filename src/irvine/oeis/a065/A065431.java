package irvine.oeis.a065;

import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A065431 Continued fraction expansion of Hardy-Littlewood constant (A065419) Product_{p prime &gt;= 5} (1-(6*p^2-4*p+1)/(p-1)^4).
 * @author Gregory Morse
 */
public class A065431 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A065431() {
    super(0, new A065419().getCR());
  }
}
