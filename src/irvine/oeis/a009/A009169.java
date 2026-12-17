package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009169 Expansion of cosh(tanh(log(1+x))).
 * @author Sean A. Irvine
 */
public class A009169 extends EgfSequence {

  /** Construct the sequence. */
  public A009169() {
    super(0, "cosh(tanh(log(1+x)))");
  }
}
