package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009689 Expansion of tan(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009689 extends EgfSequence {

  /** Construct the sequence. */
  public A009689() {
    super(0, "tan(tan(log(1+x)))");
  }
}
