package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009777 E.g.f. tanh(log(1+x))*cosh(x).
 * @author Sean A. Irvine
 */
public class A009777 extends EgfSequence {

  /** Construct the sequence. */
  public A009777() {
    super(0, "tanh(log(1+x))*cosh(x)");
  }
}
