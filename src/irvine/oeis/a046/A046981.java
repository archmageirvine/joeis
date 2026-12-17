package irvine.oeis.a046;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A046981 Denominators of Taylor series for exp(x)*cos(x).
 * @author Sean A. Irvine
 */
public class A046981 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A046981() {
    super(0, "exp(x)*cos(x)");
  }
}
