package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009384 Expansion of log(1+tanh(sin(x))).
 * @author Sean A. Irvine
 */
public class A009384 extends EgfSequence {

  /** Construct the sequence. */
  public A009384() {
    super(0, "log(1+tanh(sin(x)))");
  }
}
