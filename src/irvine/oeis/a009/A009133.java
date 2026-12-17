package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009133 Expansion of e.g.f. cosh(log(1+x)*cos(x)).
 * @author Sean A. Irvine
 */
public class A009133 extends EgfSequence {

  /** Construct the sequence. */
  public A009133() {
    super(0, "cosh((log(1+x)*cos(x)))");
  }
}
