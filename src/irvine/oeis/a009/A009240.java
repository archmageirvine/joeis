package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009240 Expansion of exp(tan(tan(x))).
 * @author Sean A. Irvine
 */
public class A009240 extends EgfSequence {

  /** Construct the sequence. */
  public A009240() {
    super(0, "exp(tan(tan(x)))");
  }
}
