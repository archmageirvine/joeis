package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009109 Expansion of e.g.f. cos(x)/cosh(sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A009109 extends EgfSequence {

  /** Construct the sequence. */
  public A009109() {
    super(0, 2, "cos(x)/cosh(sin(x))");
  }
}
