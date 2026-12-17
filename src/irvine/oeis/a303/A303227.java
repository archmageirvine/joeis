package irvine.oeis.a303;

import irvine.oeis.gf.EgfSequence;

/**
 * A303227 Number of minimal total dominating sets in the n-triangular (Johnson) graph.
 *
 * E.g.f.: exp(x^3/2) + x*exp(x*exp(x^2+x) - (x+x^2+x^3+x^4/2))
 * @author Georg Fischer
 */
public class A303227 extends EgfSequence {

  /** Construct the sequence. */
  public A303227() {
    super(0, "exp(((x^3)/2))+(x*exp(((x*exp(((x^2)+x)))-(((x+(x^2))+(x^3))+((x^4)/2)))))");
  }
}
