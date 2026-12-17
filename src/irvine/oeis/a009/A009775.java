package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009775 Exponential generating function is tanh(log(1+x)).
 * @author Sean A. Irvine
 */
public class A009775 extends EgfSequence {

  /** Construct the sequence. */
  public A009775() {
    super(0, "tanh(log(1+x))");
  }
}
