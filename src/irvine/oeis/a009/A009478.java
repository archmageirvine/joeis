package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009478 Expansion of sin(sin(x))*x.
 * @author Sean A. Irvine
 */
public class A009478 extends EgfSequence {

  /** Construct the sequence. */
  public A009478() {
    super(0, 2, "sin(sin(x))*x");
  }
}
