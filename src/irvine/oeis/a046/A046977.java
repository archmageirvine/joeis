package irvine.oeis.a046;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A046977 Denominators of Taylor series for sec(x). Also denominators of Taylor series for sech(x) = 1/cosh(x).
 * @author Sean A. Irvine
 */
public class A046977 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A046977() {
    super(0, 2, "1/cos(x)");
  }
}
