package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009386 Expansion of log(1+tanh(tan(x))).
 * @author Sean A. Irvine
 */
public class A009386 extends EgfSequence {

  /** Construct the sequence. */
  public A009386() {
    super(0, "log(1+tanh(tan(x)))");
  }
}
