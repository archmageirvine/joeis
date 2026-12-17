package irvine.oeis.a066;

import irvine.oeis.gf.GfSequence;

/**
 * A066414 Numerators of coefficients in series expansion of -512*(1+x)^3/(x-8)^3.
 * @author Sean A. Irvine
 */
public class A066414 extends GfSequence {

  /** Construct the sequence. */
  public A066414() {
    super(0, "((1+x)/(1-x/8))^3");
  }
}
