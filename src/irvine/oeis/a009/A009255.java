package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009255 Expansion of exp(tan(x)/exp(x)).
 * @author Sean A. Irvine
 */
public class A009255 extends EgfSequence {

  /** Construct the sequence. */
  public A009255() {
    super(0, "exp(tan(x)/exp(x))");
  }
}
