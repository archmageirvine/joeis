package irvine.oeis.a372;

import irvine.oeis.CompositionWordFilter;

/**
 * A372120 Numbers k such that the k-th composition in standard order is biquanimous.
 * @author Gregory Morse
 */
public class A372120 extends CompositionWordFilter {

  /** Construct the sequence. */
  public A372120() {
    super(1, p -> equalSplit(p));
  }
}
