package irvine.oeis.a215;

import irvine.oeis.gf.EgfSequence;

/**
 * A215682 n-th derivative of sec(x)^tanh(x) at x=0.
 *
 * E.g.f.: sec(x)^tanh(x)
 * @author Georg Fischer
 */
public class A215682 extends EgfSequence {

  /** Construct the sequence. */
  public A215682() {
    super(0, "exp((log(sec(x))*tanh(x)))");
  }
}
