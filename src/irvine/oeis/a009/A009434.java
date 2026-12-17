package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009434 Expansion of e.g.f: log(1+x)/cosh(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009434 extends EgfSequence {

  /** Construct the sequence. */
  public A009434() {
    super(0, "log(1+x)/cosh(tanh(x))");
  }
}
