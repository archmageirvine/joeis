package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012019 E.g.f.: exp(sin(arctan(x))).
 * @author Sean A. Irvine
 */
public class A012019 extends EgfSequence {

  /** Construct the sequence. */
  public A012019() {
    super(0, "exp(sin(atan(x)))");
  }
}
