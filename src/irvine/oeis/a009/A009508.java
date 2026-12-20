package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009508 Expansion of sin(tan(x))*x.
 * @author Sean A. Irvine
 */
public class A009508 extends EgfSequence {

  /** Construct the sequence. */
  public A009508() {
    super(0, 2, "sin(tan(x))*x");
  }
}
