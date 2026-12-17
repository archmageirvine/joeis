package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009140 Expansion of e.g.f. cosh(log(1+x)^2).
 * @author Sean A. Irvine
 */
public class A009140 extends EgfSequence {

  /** Construct the sequence. */
  public A009140() {
    super(0, "cosh((log(1+x)^2))");
  }
}
