package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009217 E.g.f. exp(sin(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009217 extends EgfSequence {

  /** Construct the sequence. */
  public A009217() {
    super(0, 2, "exp((sin(x)^2))");
  }
}
