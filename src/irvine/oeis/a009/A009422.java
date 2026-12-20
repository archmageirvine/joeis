package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009422 Expansion of log(1+x)*log(1+tan(x)).
 * @author Sean A. Irvine
 */
public class A009422 extends EgfSequence {

  /** Construct the sequence. */
  public A009422() {
    super(0, "log(1+x)*log(1+tan(x))");
  }
}
