package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347339 E.g.f.: exp( (exp(x) - 1) * exp(exp(x) - 1) ).
 *
 * E.g.f.: exp( (exp(x) - 1) * exp(exp(x) - 1) )
 * @author Georg Fischer
 */
public class A347339 extends EgfSequence {

  /** Construct the sequence. */
  public A347339() {
    super(0, "exp(((exp(x)-1)*exp((exp(x)-1))))");
  }
}
