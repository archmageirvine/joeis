package irvine.oeis.a202;

import irvine.oeis.gf.EgfSequence;

/**
 * A202364 Number of n-permutations with at least one cycle of length &gt;=4.
 *
 * E.g.f.: 1/(1-x) - exp(x + x^2/2 + x^3/3)
 * @author Georg Fischer
 */
public class A202364 extends EgfSequence {

  /** Construct the sequence. */
  public A202364() {
    super(0, "(1/(1-x))-exp(((x+((x^2)/2))+((x^3)/3)))");
  }
}
