package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009277 E.g.f. exp(tanh(x)^2) (even powers only).
 * @author Sean A. Irvine
 */
public class A009277 extends EgfSequence {

  /** Construct the sequence. */
  public A009277() {
    super(0, 2, "exp((tanh(x)^2))");
  }
}
