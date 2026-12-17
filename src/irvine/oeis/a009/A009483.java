package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009483 E.g.f. sin(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009483 extends EgfSequence {

  /** Construct the sequence. */
  public A009483() {
    super(0, "sin(sin(x)*exp(x))");
  }
}
