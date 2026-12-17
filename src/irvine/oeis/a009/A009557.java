package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009557 Expansion of e.g.f. sin(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009557 extends EgfSequence {

  /** Construct the sequence. */
  public A009557() {
    super(0, "sin(x)/cosh(log(1+x))");
  }
}
