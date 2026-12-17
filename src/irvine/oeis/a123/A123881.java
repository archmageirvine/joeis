package irvine.oeis.a123;

import irvine.oeis.gf.EgfSequence;

/**
 * A123881 Expansion of e.g.f.: exp( 2*(exp(x)-1)/(2-exp(x)) ).
 *
 * E.g.f.: exp( 2*(exp(x)-1)/(2-exp(x)) )
 * @author Georg Fischer
 */
public class A123881 extends EgfSequence {

  /** Construct the sequence. */
  public A123881() {
    super(0, "exp(((2*(exp(x)-1))/(2-exp(x))))");
  }
}
