package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009783 Expansion of e.g.f.: tanh(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009783 extends EgfSequence {

  /** Construct the sequence. */
  public A009783() {
    super(0, "tanh((log(1+x)*cos(x)))");
  }
}
