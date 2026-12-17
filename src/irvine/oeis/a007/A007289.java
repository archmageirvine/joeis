package irvine.oeis.a007;

import irvine.oeis.gf.EgfSequence;

/**
 * A007289 Expansion of e.g.f. (sin(2*x) + cos(x)) / cos(3*x).
 * @author Sean A. Irvine
 */
public class A007289 extends EgfSequence {

  /** Construct the sequence. */
  public A007289() {
    super(0, "(sin(2*x)+cos(x))/cos(3*x)");
  }
}
