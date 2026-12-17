package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013483 E.g.f.: sin(cos(x)-sech(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013483 extends EgfSequence {

  /** Construct the sequence. */
  public A013483() {
    super(0, 2, "sin((cos(x)-sech(x)))");
  }
}
