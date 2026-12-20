package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009673 Expansion of tan(sin(x)*x).
 * @author Sean A. Irvine
 */
public class A009673 extends EgfSequence {

  /** Construct the sequence. */
  public A009673() {
    super(0, 2, "tan(sin(x)*x)");
  }
}
