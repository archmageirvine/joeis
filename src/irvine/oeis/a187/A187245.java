package irvine.oeis.a187;

import irvine.oeis.gf.EgfSequence;

/**
 * A187245 Number of permutations of [n] having no cycle with 2 alternating runs (it is assumed that the smallest element of the cycle is in the first position).
 *
 * E.g.f.: exp((4*exp(x)-exp(2*x)-3-2*x)/4)/(1-x)
 * @author Georg Fischer
 */
public class A187245 extends EgfSequence {

  /** Construct the sequence. */
  public A187245() {
    super(0, "exp((((((4*exp(x))-exp((2*x)))-3)-(2*x))/4))/(1-x)");
  }
}
