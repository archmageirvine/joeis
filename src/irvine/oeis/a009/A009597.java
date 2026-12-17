package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009597 Expansion of sinh(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009597 extends EgfSequence {

  /** Construct the sequence. */
  public A009597() {
    super(0, "sinh(sinh(log(1+x)))");
  }
}
