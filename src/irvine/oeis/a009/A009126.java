package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009126 Expansion of e.g.f. cosh(log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009126 extends EgfSequence {

  /** Construct the sequence. */
  public A009126() {
    super(0, "cosh(log(1+tanh(x)))");
  }
}
