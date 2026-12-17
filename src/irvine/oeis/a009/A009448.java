package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009448 E.g.f. sin(x*exp(x)).
 * @author Sean A. Irvine
 */
public class A009448 extends EgfSequence {

  /** Construct the sequence. */
  public A009448() {
    super(0, "sin(x*exp(x))");
  }
}
