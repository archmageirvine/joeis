package irvine.oeis.a066;

import irvine.oeis.a065.A065414;
import irvine.oeis.cons.CertifiedContinuedFractionSequence;

/**
 * A066517 Continued fraction expansion of Artin constant of rank 2: product(1-1/(p^3-p^2), p=prime).
 * @author Gregory Morse
 */
public class A066517 extends CertifiedContinuedFractionSequence {

  /** Construct the sequence. */
  public A066517() {
    super(0, new A065414().getCR());
  }
}
