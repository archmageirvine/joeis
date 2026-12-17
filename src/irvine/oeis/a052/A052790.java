package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052790 Expansion of e.g.f.: x^2*log(1-x)^4.
 * @author Sean A. Irvine
 */
public class A052790 extends EgfSequence {

  /** Construct the sequence. */
  public A052790() {
    super(0, "x^2*log(-1/(-1+x))^4");
  }
}
