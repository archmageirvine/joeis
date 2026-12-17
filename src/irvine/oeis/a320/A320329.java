package irvine.oeis.a320;

import irvine.oeis.gf.EgfSequence;

/**
 * A320329 Row sums of A174790.
 *
 * E.g.f.: 1/sqrt(1 - 4*x) + exp(x)*(1 + x) + 1/(2*x - 1)
 * @author Georg Fischer
 */
public class A320329 extends EgfSequence {

  /** Construct the sequence. */
  public A320329() {
    super(0, "((1/sqrt((1-(4*x))))+(exp(x)*(1+x)))+(1/((2*x)-1))");
  }
}
