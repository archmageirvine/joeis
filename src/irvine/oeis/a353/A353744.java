package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353744 Numbers k such that the k-th composition in standard order has all equal run-lengths.
 * @author Gregory Morse
 */
public class A353744 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353744() {
    super(1, p -> sameOrDistinct(p, false, true));
  }
}
