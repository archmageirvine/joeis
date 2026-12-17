package irvine.oeis.a097;

import irvine.oeis.gf.EgfSequence;

/**
 * A097237 Number of hierarchical orderings ("societies") of n labeled elements ("individuals") with at least two occupied levels.
 *
 * E.g.f.: exp(-(exp(x)^2-2*exp(x)+1)/(-2+exp(x)))
 * @author Georg Fischer
 */
public class A097237 extends EgfSequence {

  /** Construct the sequence. */
  public A097237() {
    super(1, "exp((-((((exp(x)^2)-(2*exp(x)))+1)/((-2)+exp(x)))))");
  }
}
