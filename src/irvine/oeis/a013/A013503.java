package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013503 E.g.f. exp(sec(x)-sech(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A013503 extends EgfSequence {

  /** Construct the sequence. */
  public A013503() {
    super(0, 2, "exp((sec(x)-sech(x)))");
  }
}
