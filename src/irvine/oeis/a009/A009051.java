package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009051 Expansion of e.g.f. cos(sin(x)/cosh(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009051 extends EgfSequence {

  /** Construct the sequence. */
  public A009051() {
    super(0, 2, "cos((sin(x)/cosh(x)))");
  }
}
