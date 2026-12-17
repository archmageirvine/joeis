package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009735 Expansion of tan(x)*exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009735 extends EgfSequence {

  /** Construct the sequence. */
  public A009735() {
    super(0, "exp(sin(x))*tan(x)");
  }
}
