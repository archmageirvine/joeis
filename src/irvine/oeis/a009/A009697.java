package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009697 Expansion of tan(tan(x))*exp(x).
 * @author Sean A. Irvine
 */
public class A009697 extends EgfSequence {

  /** Construct the sequence. */
  public A009697() {
    super(0, "tan(tan(x))*exp(x)");
  }
}
