package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009541 Expansion of sin(x)*exp(sin(x)).
 * @author Sean A. Irvine
 */
public class A009541 extends EgfSequence {

  /** Construct the sequence. */
  public A009541() {
    super(0, "exp(sin(x))*sin(x)");
  }
}
