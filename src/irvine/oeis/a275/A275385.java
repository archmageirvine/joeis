package irvine.oeis.a275;

import irvine.oeis.gf.EgfSequence;

/**
 * A275385 Number of labeled functional digraphs on n nodes with only odd sized cycles and such that every vertex is at a distance of at most 1 from a cycle.
 *
 * E.g.f.: sqrt((1 + x*exp(x))/(1 - x*exp(x)))
 * @author Georg Fischer
 */
public class A275385 extends EgfSequence {

  /** Construct the sequence. */
  public A275385() {
    super(0, "exp((log(((1+(x*exp(x)))/(1-(x*exp(x)))))*(1/2)))");
  }
}
