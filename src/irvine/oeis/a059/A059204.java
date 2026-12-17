package irvine.oeis.a059;

import irvine.oeis.gf.EgfSequence;

/**
 * A059204 Number of non-unimodal permutations of n items (i.e., those which do not simply go up for the first part and then down for the rest, but at some point go down then up).
 *
 * E.g.f.: (1+x)/(2*(1-x))-exp(2*x)/2
 * @author Georg Fischer
 */
public class A059204 extends EgfSequence {

  /** Construct the sequence. */
  public A059204() {
    super(0, "((1+x)/(2*(1-x)))-(exp((2*x))/2)");
  }
}
