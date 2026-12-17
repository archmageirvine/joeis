package irvine.oeis.a046;

import irvine.oeis.gf.DenominatorGfSequence;

/**
 * A046991 Denominators of Taylor series for log(1/cos(x)). Also from log(cos(x)).
 * @author Sean A. Irvine
 */
public class A046991 extends DenominatorGfSequence {

  /** Construct the sequence. */
  public A046991() {
    super(0, 2, "log(cos(x))");
  }
}
