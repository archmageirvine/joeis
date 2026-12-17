package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009214 E.g.f. exp(x*sin(x)) (even powers only).
 * @author Sean A. Irvine
 */
public class A009214 extends EgfSequence {

  /** Construct the sequence. */
  public A009214() {
    super(0, 2, "exp(x*sin(x))");
  }
}
