package irvine.oeis.a374;

import irvine.oeis.CompositionWordFilter;

/**
 * A374249 Numbers k such that the k-th composition in standard order has its equal parts contiguous.
 * @author Gregory Morse
 */
public class A374249 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A374249() {
    super(1, p -> !containsPattern(p, 1, 2, 1) && !containsPattern(p, 2, 1, 2));
  }
}
