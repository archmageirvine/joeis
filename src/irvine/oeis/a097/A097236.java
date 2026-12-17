package irvine.oeis.a097;

import irvine.oeis.gf.EgfSequence;

/**
 * A097236 Number of hierarchical orderings ("societies") with at least 2 elements ("individuals") on each level for n labeled elements.
 *
 * E.g.f.: exp(-(-exp(x)+1+x)/(2-exp(x)+x))
 * @author Georg Fischer
 */
public class A097236 extends EgfSequence {

  /** Construct the sequence. */
  public A097236() {
    super(1, "exp((-((((-exp(x))+1)+x)/((2-exp(x))+x))))");
  }
}
