package irvine.oeis.a012;

import irvine.oeis.gf.EgfSequence;

/**
 * A012303 Expansion of e.g.f. sech(sin(x)*sin(x)), even powers only.
 * @author Sean A. Irvine
 */
public class A012303 extends EgfSequence {

  /** Construct the sequence. */
  public A012303() {
    super(0, 2, "sech((sin(x)^2))");
  }
}
