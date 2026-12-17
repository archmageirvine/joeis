package irvine.oeis.a059;

import irvine.oeis.gf.EgfSequence;

/**
 * A059171 Size of largest conjugacy class in S_n, the symmetric group on n symbols.
 *
 * E.g.f.: x - x^2/2 - x*log(1-x)
 * @author Georg Fischer
 */
public class A059171 extends EgfSequence {

  /** Construct the sequence. */
  public A059171() {
    super(1, "(x-((x^2)/2))-(x*log((1-x)))");
  }
}
