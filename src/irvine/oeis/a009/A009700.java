package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009700 Expansion of tan(tan(x))*x.
 * @author Sean A. Irvine
 */
public class A009700 extends EgfSequence {

  /** Construct the sequence. */
  public A009700() {
    super(0, 2, "tan(tan(x))*x");
  }
}
