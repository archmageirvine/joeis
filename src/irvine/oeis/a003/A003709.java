package irvine.oeis.a003;

import irvine.oeis.gf.EgfSequence;

/**
 * A003709 E.g.f. cos(sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A003709 extends EgfSequence {

  /** Construct the sequence. */
  public A003709() {
    super(0, 2, "cos(sin(x))");
  }
}
