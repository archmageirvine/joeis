package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009045 Expansion of cos(sin(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009045 extends EgfSequence {

  /** Construct the sequence. */
  public A009045() {
    super(0, "cos(sin(x))/exp(x)");
  }
}
