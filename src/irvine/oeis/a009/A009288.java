package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009288 Expansion of exp(x)/cos(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009288 extends EgfSequence {

  /** Construct the sequence. */
  public A009288() {
    super(0, "exp(x)/cos(log(1+x))");
  }
}
