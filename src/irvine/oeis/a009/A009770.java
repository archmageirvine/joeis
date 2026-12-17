package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009770 Expansion of tanh(log(1+log(1+x))).
 * @author Sean A. Irvine
 */
public class A009770 extends EgfSequence {

  /** Construct the sequence. */
  public A009770() {
    super(0, "tanh(log(1+log(1+x)))");
  }
}
