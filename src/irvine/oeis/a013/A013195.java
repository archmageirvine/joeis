package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013195 E.g.f.: log(sec(x) + arcsin(x)).
 * @author Sean A. Irvine
 */
public class A013195 extends EgfSequence {

  /** Construct the sequence. */
  public A013195() {
    super(0, "log((sec(x)+asin(x)))");
  }
}
