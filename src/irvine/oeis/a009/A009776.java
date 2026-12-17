package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009776 E.g.f.: tanh(log(1+x))*cos(x).
 * @author Sean A. Irvine
 */
public class A009776 extends EgfSequence {

  /** Construct the sequence. */
  public A009776() {
    super(0, "tanh(log(1+x))*cos(x)");
  }
}
