package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009771 Expansion of tanh(log(1+sin(x))).
 * @author Sean A. Irvine
 */
public class A009771 extends EgfSequence {

  /** Construct the sequence. */
  public A009771() {
    super(0, "tanh(log(1+sin(x)))");
  }
}
