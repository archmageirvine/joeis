package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009377 E.g.f. log(1 + tan(x)*sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009377 extends EgfSequence {

  /** Construct the sequence. */
  public A009377() {
    super(0, 2, "log(1 + tan(x)*sin(x))");
  }
}
