package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009349 Expansion of log(1+sinh(tanh(x))).
 * @author Sean A. Irvine
 */
public class A009349 extends EgfSequence {

  /** Construct the sequence. */
  public A009349() {
    super(0, "log(1+sinh(tanh(x)))");
  }
}
