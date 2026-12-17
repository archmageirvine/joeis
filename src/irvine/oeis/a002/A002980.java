package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002980 E.g.f: 1/(1 - sin(x) + sin(x)^2 - sin(x)^3).
 * @author Sean A. Irvine
 */
public class A002980 extends EgfSequence {

  /** Construct the sequence. */
  public A002980() {
    super(0, "1/(1-sin(x)+sin(x)^2-sin(x)^3)");
  }
}
