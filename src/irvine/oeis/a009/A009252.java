package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009252 E.g.f. exp(x*tan(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009252 extends EgfSequence {

  /** Construct the sequence. */
  public A009252() {
    super(0, 2, "exp(x*tan(x))");
  }
}
