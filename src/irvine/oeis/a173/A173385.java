package irvine.oeis.a173;

import irvine.oeis.gf.EgfSequence;

/**
 * A173385 The number of permutations that avoid the pattern 122'1', that is, out of four consecutive elements in a permutation we never have the situation that the first two elements form an ascent while the last two elements form a descent.
 *
 * E.g.f.: (1/2)+(1/4)*tan(x)*(1+exp(2*x) + 2*exp(x)*sin(x)) + (1/2)*exp(x)*cos(x)
 * @author Georg Fischer
 */
public class A173385 extends EgfSequence {

  /** Construct the sequence. */
  public A173385() {
    super(0, "((1/2)+(((1/4)*tan(x))*((1+exp((2*x)))+((2*exp(x))*sin(x)))))+(((1/2)*exp(x))*cos(x))");
  }
}
