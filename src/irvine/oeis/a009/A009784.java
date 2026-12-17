package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009784 Expansion of tanh(log(1+x)*cosh(x)).
 * @author Sean A. Irvine
 */
public class A009784 extends EgfSequence {

  /** Construct the sequence. */
  public A009784() {
    super(0, "tanh((log(1+x)*cosh(x)))");
  }
}
