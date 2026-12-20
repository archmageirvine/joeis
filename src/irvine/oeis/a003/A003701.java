package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003701 Expansion of e.g.f. exp(x)/cos(x).
 * @author Sean A. Irvine
 */
public class A003701 extends EgfSequence {

  /** Construct the sequence. */
  public A003701() {
    super(0, "exp(x)/cos(x)");
  }
}
