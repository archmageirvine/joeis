package irvine.oeis.a390;

import irvine.oeis.CompositionWordFilter;

/**
 * A390673 Numbers k such that the k-th composition in standard order has all distinct first sums.
 * @author Gregory Morse
 */
public class A390673 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A390673() {
    super(1, p -> distinctFirstSums(p));
  }
}
