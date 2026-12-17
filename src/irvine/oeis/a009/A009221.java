package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009221 Expansion of exp(sinh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009221 extends EgfSequence {

  /** Construct the sequence. */
  public A009221() {
    super(0, "exp(sinh(tan(x)))");
  }
}
