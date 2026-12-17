package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013465 Expansion of e.g.f. cos(arctan(x) - arctanh(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013465 extends EgfSequence {

  /** Construct the sequence. */
  public A013465() {
    super(0, 2, "cos((atan(x)-atanh(x)))");
  }
}
