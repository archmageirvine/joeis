package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009611 Expansion of sinh(tan(x)*x).
 * @author Sean A. Irvine
 */
public class A009611 extends EgfSequence {

  /** Construct the sequence. */
  public A009611() {
    super(0, 2, "sinh(tan(x)*x)");
  }
}
