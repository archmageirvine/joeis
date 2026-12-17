package irvine.oeis.a187;

import irvine.oeis.gf.EgfSequence;

/**
 * A187251 Number of permutations of [n] having no cycle with 3 or more alternating runs (it is assumed that the smallest element of a cycle is in the first position).
 *
 * E.g.f.: exp( (2*x-1+exp(2*x))/4 )
 * @author Georg Fischer
 */
public class A187251 extends EgfSequence {

  /** Construct the sequence. */
  public A187251() {
    super(0, "exp(((((2*x)-1)+exp((2*x)))/4))");
  }
}
