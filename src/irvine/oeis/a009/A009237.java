package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009237 Expansion of exp(tan(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009237 extends EgfSequence {

  /** Construct the sequence. */
  public A009237() {
    super(0, "exp(tan(log(1+x)))");
  }
}
