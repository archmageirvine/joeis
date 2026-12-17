package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009311 E.g.f. log(1+log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009311 extends EgfSequence {

  /** Construct the sequence. */
  public A009311() {
    super(0, "log(1+log(1+tanh(x)))");
  }
}
