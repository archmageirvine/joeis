package irvine.oeis.a351;

import irvine.oeis.CompositionRunFilter;

/**
 * A351596 Numbers k such that the k-th composition in standard order has all distinct run-lengths.
 * @author Gregory Morse
 */
public class A351596 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A351596() {
    super(1, p -> sameOrDistinct(p, false, false));
  }
}
