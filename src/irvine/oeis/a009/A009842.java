package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009842 Expansion of tanh(x)/cosh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009842 extends EgfSequence {

  /** Construct the sequence. */
  public A009842() {
    super(0, "tanh(x)/cosh(log(1+x))");
  }
}
