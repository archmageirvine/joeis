package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052846 E.g.f.: (1-exp(x))*log(2-exp(x)).
 * @author Sean A. Irvine
 */
public class A052846 extends EgfSequence {

  /** Construct the sequence. */
  public A052846() {
    super(0, "log(-1/(-2+exp(x)))*exp(x)-log(-1/(-2+exp(x)))");
  }
}
