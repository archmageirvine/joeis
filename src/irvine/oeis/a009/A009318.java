package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009318 Expansion of log(1+log(1+x))/exp(x).
 * @author Sean A. Irvine
 */
public class A009318 extends EgfSequence {

  /** Construct the sequence. */
  public A009318() {
    super(0, "log(1+log(1+x))/exp(x)");
  }
}
