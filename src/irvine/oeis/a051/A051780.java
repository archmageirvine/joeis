package irvine.oeis.a051;

import irvine.oeis.gf.GfSequence;

/**
 * A051780 Numerators of Taylor series expansion of (exp(1-exp(x))-1)/(1-exp(x)).
 * @author Sean A. Irvine
 */
public class A051780 extends GfSequence {

  /** Construct the sequence. */
  public A051780() {
    super(0, "(exp(1-exp(x))-1)/(1-exp(x))");
  }
}
