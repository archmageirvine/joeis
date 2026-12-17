package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009251 Expansion of exp(tan(x)*sinh(x)).
 * @author Sean A. Irvine
 */
public class A009251 extends EgfSequence {

  /** Construct the sequence. */
  public A009251() {
    super(0, 2, "exp((tan(x)*sinh(x)))");
  }
}
