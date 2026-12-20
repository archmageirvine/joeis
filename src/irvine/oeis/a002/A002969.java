package irvine.oeis.a002;

import irvine.oeis.gf.EgfSequence;

/**
 * A002969 E.g.f. 1/(1 - sin(x) + sin(x)^2).
 * @author Sean A. Irvine
 */
public class A002969 extends EgfSequence {

  /** Construct the sequence. */
  public A002969() {
    super(0, "1/(1-sin(x)+sin(x)^2)");
  }
}
