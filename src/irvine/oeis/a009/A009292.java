package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009292 Expansion of exp(x)/cos(tanh(x)).
 * @author Sean A. Irvine
 */
public class A009292 extends EgfSequence {

  /** Construct the sequence. */
  public A009292() {
    super(0, "exp(x)/cos(tanh(x))");
  }
}
