package irvine.oeis.a202;

import irvine.oeis.gf.EgfSequence;

/**
 * A202038 Hafnian of a +/-1 array.
 *
 * E.g.f.: sqrt(2/(1 + exp(4*x)))
 * @author Georg Fischer
 */
public class A202038 extends EgfSequence {

  /** Construct the sequence. */
  public A202038() {
    super(0, "sqrt((2/(1+exp((4*x)))))");
  }
}
