package irvine.oeis.a066;

import irvine.oeis.a065.A065418;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A066654 Continued fraction for the Hardy-Littlewood constant Product_{p prime &gt;= 5} (1-(3*p-1)/(p-1)^3).
 * @author Gregory Morse
 */
public class A066654 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A066654() {
    super(0, new A065418().getCR());
  }
}
