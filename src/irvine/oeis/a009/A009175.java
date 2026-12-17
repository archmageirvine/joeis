package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009175 Expansion of cosh(x)*cos(sin(x)).
 * @author Sean A. Irvine
 */
public class A009175 extends EgfSequence {

  /** Construct the sequence. */
  public A009175() {
    super(0, 2, "cosh(x)*cos(sin(x))");
  }
}
