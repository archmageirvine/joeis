package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009189 Expansion of e.g.f.: exp(cos(x)*x).
 * @author Sean A. Irvine
 */
public class A009189 extends EgfSequence {

  /** Construct the sequence. */
  public A009189() {
    super(0, "exp(x*cos(x))");
  }
}
