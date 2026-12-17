package irvine.oeis.a009;

import irvine.oeis.gf.EgfSequence;

/**
 * A009022 Expansion of e.g.f. cos(log(1+tanh(x))).
 * @author Sean A. Irvine
 */
public class A009022 extends EgfSequence {

  /** Construct the sequence. */
  public A009022() {
    super(0, "cos(log(1+tanh(x)))");
  }
}
