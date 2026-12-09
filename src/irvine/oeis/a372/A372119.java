package irvine.oeis.a372;

import irvine.oeis.CompositionWordFilter;

/**
 * A372119 Numbers k such that the k-th composition in standard order is not biquanimous.
 * @author Gregory Morse
 */
public class A372119 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A372119() {
    super(1, p -> !equalSplit(p));
  }
}
