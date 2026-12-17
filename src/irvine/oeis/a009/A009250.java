package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009250 E.g.f. exp(tan(x)*sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009250 extends EgfSequence {

  /** Construct the sequence. */
  public A009250() {
    super(0, 2, "exp((tan(x)*sin(x)))");
  }
}
