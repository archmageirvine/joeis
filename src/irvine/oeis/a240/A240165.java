package irvine.oeis.a240;

import irvine.oeis.gf.EgfSequence;

/**
 * A240165 E.g.f.: exp( x*(1 + exp(2*x)) ).
 *
 * E.g.f.: exp( x*(1 + exp(2*x)) )
 * @author Georg Fischer
 */
public class A240165 extends EgfSequence {

  /** Construct the sequence. */
  public A240165() {
    super(0, "exp((x*(1+exp((2*x)))))");
  }
}
