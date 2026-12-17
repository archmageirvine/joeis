package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009583 Expansion of e.g.f. sinh(log(1+x)/cosh(x)).
 * @author Sean A. Irvine
 */
public class A009583 extends EgfSequence {

  /** Construct the sequence. */
  public A009583() {
    super(0, "sinh((log(1+x)/cosh(x)))");
  }
}
