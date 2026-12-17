package irvine.oeis.a000;

import irvine.oeis.gf.EgfSequence;

/**
 * A000828 E.g.f. cos(x)/(cos(x) - sin(x)).
 * @author Sean A. Irvine
 */
public class A000828 extends EgfSequence {

  /** Construct the sequence. */
  public A000828() {
    super(0, "1/(1-tan(x))");
  }
}
