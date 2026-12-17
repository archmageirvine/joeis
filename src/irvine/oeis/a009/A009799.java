package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009799 E.g.f. tanh(sin(x)*exp(x)).
 * @author Sean A. Irvine
 */
public class A009799 extends EgfSequence {

  /** Construct the sequence. */
  public A009799() {
    super(0, "tanh((sin(x)*exp(x)))");
  }
}
