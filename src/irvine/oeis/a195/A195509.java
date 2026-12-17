package irvine.oeis.a195;

import irvine.oeis.gf.EgfSequence;

/**
 * A195509 Expansion of e.g.f. (exp(x*exp(x)) + exp(x/exp(x)))/2.
 *
 * E.g.f.: (exp(x*exp(x)) + exp(x/exp(x)))/2
 * @author Georg Fischer
 */
public class A195509 extends EgfSequence {

  /** Construct the sequence. */
  public A195509() {
    super(0, "(exp((x*exp(x)))+exp((x/exp(x))))/2");
  }
}
