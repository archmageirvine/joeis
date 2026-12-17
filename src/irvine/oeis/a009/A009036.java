package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009036 Expansion of cos(sin(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009036 extends EgfSequence {

  /** Construct the sequence. */
  public A009036() {
    super(0, "cos(sin(log(1+x)))");
  }
}
