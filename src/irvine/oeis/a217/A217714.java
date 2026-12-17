package irvine.oeis.a217;

import irvine.oeis.gf.EgfSequence;

/**
 * A217714 Modified Euler numbers.
 *
 * E.g.f.: 1/cosh(x) + tanh(x) + 1 - exp(x).
 * @author Georg Fischer
 */
public class A217714 extends EgfSequence {

  /** Construct the sequence. */
  public A217714() {
    super(0, "(((1/cosh(x))+tanh(x))+1)-exp(x)");
  }
}
