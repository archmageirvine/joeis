package irvine.oeis.a347;

import irvine.oeis.gf.EgfSequence;

/**
 * A347340 E.g.f.: exp( exp(exp(x) - 1) - exp(x) ).
 *
 * E.g.f.: exp( exp(exp(x) - 1) - exp(x) )
 * @author Georg Fischer
 */
public class A347340 extends EgfSequence {

  /** Construct the sequence. */
  public A347340() {
    super(0, "exp((exp((exp(x)-1))-exp(x)))");
  }
}
