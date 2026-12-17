package irvine.oeis.a290;

import irvine.oeis.gf.EgfSequence;

/**
 * A290716 Number of minimal dominating sets in the n-triangular (Johnson) graph.
 *
 * E.g.f.: exp(x^2/2) + x*exp(x*exp(x) - (x+x^2/2))
 * @author Georg Fischer
 */
public class A290716 extends EgfSequence {

  /** Construct the sequence. */
  public A290716() {
    super(0, "exp(((x^2)/2))+(x*exp(((x*exp(x))-(x+((x^2)/2)))))");
  }
}
