package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013321 E.g.f.: sech(exp(x)-cos(x)).
 * @author Sean A. Irvine
 */
public class A013321 extends EgfSequence {

  /** Construct the sequence. */
  public A013321() {
    super(0, "sech((exp(x)-cos(x)))");
  }
}
