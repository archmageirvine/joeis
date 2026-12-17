package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009773 Expansion of tanh(log(1+tan(x))).
 * @author Sean A. Irvine
 */
public class A009773 extends EgfSequence {

  /** Construct the sequence. */
  public A009773() {
    super(0, "tanh(log(1+tan(x)))");
  }
}
