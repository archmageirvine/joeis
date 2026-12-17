package irvine.oeis.a124;

import irvine.oeis.gf.EgfSequence;

/**
 * A124311 a(n) = Sum_{i=0..n} (-2)^i*binomial(n,i)*B(i) where B(n) = Bell numbers A000110(n).
 *
 * E.g.f.: exp(exp(-2*x)-1+x)
 * @author Georg Fischer
 */
public class A124311 extends EgfSequence {

  /** Construct the sequence. */
  public A124311() {
    super(0, "exp(((exp((-(2*x)))-1)+x))");
  }
}
