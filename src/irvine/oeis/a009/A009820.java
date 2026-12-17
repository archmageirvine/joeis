package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009820 Expansion of tanh(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009820 extends EgfSequence {

  /** Construct the sequence. */
  public A009820() {
    super(0, "tanh(tanh(log(1+x)))");
  }
}
