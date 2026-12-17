package irvine.oeis.a052;

import irvine.oeis.gf.EgfSequence;

/**
 * A052783 Expansion of e.g.f. x*log(-1/(-1+x))^5.
 * @author Sean A. Irvine
 */
public class A052783 extends EgfSequence {

  /** Construct the sequence. */
  public A052783() {
    super(0, "x*(log((1/(1-x)))^5)");
  }
}
