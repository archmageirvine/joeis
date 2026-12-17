package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009802 Expansion of tanh(sinh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009802 extends EgfSequence {

  /** Construct the sequence. */
  public A009802() {
    super(0, "tanh(sinh(log(1+x)))");
  }
}
