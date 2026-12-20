package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009515 E.g.f. sin(x*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009515 extends EgfSequence {

  /** Construct the sequence. */
  public A009515() {
    super(0, 2, "sin(x*tan(x))");
  }
}
