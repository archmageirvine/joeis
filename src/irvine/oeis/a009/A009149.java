package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009149 Expansion of e.g.f. cosh(sin(x)*x), even powers only.
 * @author Sean A. Irvine
 */
public class A009149 extends EgfSequence {

  /** Construct the sequence. */
  public A009149() {
    super(0, 2, "cosh((x*sin(x)))");
  }
}
