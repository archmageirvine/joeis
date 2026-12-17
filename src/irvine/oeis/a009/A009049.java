package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009049 Expansion of cos(sin(x)*log(1+x)).
 * @author Sean A. Irvine
 */
public class A009049 extends EgfSequence {

  /** Construct the sequence. */
  public A009049() {
    super(0, "cos((sin(x)*log(1+x)))");
  }
}
