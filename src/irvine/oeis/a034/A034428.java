package irvine.oeis.a034;

import irvine.oeis.gf.EgfSequence;

/**
 * A034428 E.g.f.: 1 - (1-x)*(tan(x) + sec(x)).
 * @author Sean A. Irvine
 */
public class A034428 extends EgfSequence {

  /** Construct the sequence. */
  public A034428() {
    super(0, "1-(1-x)*(tan(x)+sec(x))");
  }
}
