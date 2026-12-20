package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009379 Expansion of log(1+tan(x)*x).
 * @author Sean A. Irvine
 */
public class A009379 extends EgfSequence {

  /** Construct the sequence. */
  public A009379() {
    super(0, 2, "log(1+tan(x)*x)");
  }
}
