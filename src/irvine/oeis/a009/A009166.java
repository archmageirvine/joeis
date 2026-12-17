package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009166 Expansion of cosh(tan(x)*x).
 * @author Sean A. Irvine
 */
public class A009166 extends EgfSequence {

  /** Construct the sequence. */
  public A009166() {
    super(0, 2, "cosh((x*tan(x)))");
  }
}
