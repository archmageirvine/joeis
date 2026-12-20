package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009667 E.g.f.  tan(sin(x))*x, even numbered terms only.
 * @author Sean A. Irvine
 */
public class A009667 extends EgfSequence {

  /** Construct the sequence. */
  public A009667() {
    super(0, 2, "tan(sin(x))*x");
  }
}
