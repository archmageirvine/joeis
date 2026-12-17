package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009196 Expansion of e.g.f. exp(log(1+x)/cos(x)).
 * @author Sean A. Irvine
 */
public class A009196 extends EgfSequence {

  /** Construct the sequence. */
  public A009196() {
    super(0, "exp((log(1+x)/cos(x)))");
  }
}
