package irvine.oeis.a066;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A066415 Denominators of coefficients in series expansion of -512*(1+x)^3/(x-8)^3.
 * @author Sean A. Irvine
 */
public class A066415 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A066415() {
    super(0, "((1+x)/(1-x/8))^3");
  }
}
