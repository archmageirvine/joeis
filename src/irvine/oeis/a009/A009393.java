package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009393 Expansion of e.g.f. log(1+tanh(x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009393 extends EgfSequence {

  /** Construct the sequence. */
  public A009393() {
    super(0, "log(1+tanh(x))/exp(x)");
  }
}
