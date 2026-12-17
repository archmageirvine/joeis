package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215683 n-th derivative of sech(x)^tanh(x) at x=0.
 *
 * E.g.f.: sech(x)^tanh(x)
 * @author Georg Fischer
 */
public class A215683 extends EgfSequence {

  /** Construct the sequence. */
  public A215683() {
    super(0, "exp((log(sech(x))*tanh(x)))");
  }
}
