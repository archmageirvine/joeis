package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009199 Expansion of e.g.f. exp(log(1+x)^2).
 * @author Sean A. Irvine
 */
public class A009199 extends EgfSequence {

  /** Construct the sequence. */
  public A009199() {
    super(0, "exp((log(1+x)^2))");
  }
}
