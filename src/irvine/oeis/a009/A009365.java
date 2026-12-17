package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009365 Expansion of log(1+tan(sinh(x))).
 * @author Sean A. Irvine
 */
public class A009365 extends EgfSequence {

  /** Construct the sequence. */
  public A009365() {
    super(0, "log(1+tan(sinh(x)))");
  }
}
