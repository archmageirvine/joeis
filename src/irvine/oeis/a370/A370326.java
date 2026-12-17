package irvine.oeis.a370;

import irvine.oeis.gf.EgfSequence;

/**
 * A370326 E.g.f.: exp(Sum_{k&gt;=1} binomial(2*k,k) * x^k).
 * @author Georg Fischer
 */
public class A370326 extends EgfSequence {

  /** Construct the sequence. */
  public A370326() {
    super(0, "exp(((1/sqrt((1-(4*x))))-1))");
  }
}
