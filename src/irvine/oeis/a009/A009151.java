package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009151 Expansion of cosh(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009151 extends EgfSequence {

  /** Construct the sequence. */
  public A009151() {
    super(0, "cosh(sinh(log(1+x)))");
  }
}
