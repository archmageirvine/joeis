package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009408 Expansion of log(1+x)*cos(tan(x)).
 * @author Sean A. Irvine
 */
public class A009408 extends EgfSequence {

  /** Construct the sequence. */
  public A009408() {
    super(0, "log(1+x)*cos(tan(x))");
  }
}
