package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013329 Expansion of e.g.f.: arcsin(exp(x) - sec(x)).
 * @author Sean A. Irvine
 */
public class A013329 extends EgfSequence {

  /** Construct the sequence. */
  public A013329() {
    super(0, "asin((exp(x)-sec(x)))");
  }
}
