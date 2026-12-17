package irvine.oeis.a013;

import irvine.oeis.gf.EgfSequence;

/**
 * A013102 Expansion of e.g.f: sech(arcsinh(x)+tan(x)).
 * @author Sean A. Irvine
 */
public class A013102 extends EgfSequence {

  /** Construct the sequence. */
  public A013102() {
    super(0, 2, "sech((asinh(x)+tan(x)))");
  }
}
