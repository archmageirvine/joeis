package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353431 Numbers k such that the k-th composition in standard order is empty, a singleton, or has its own run- lengths as a subsequence (not necessarily consecutive) that is already counted.
 * @author Gregory Morse
 */
public class A353431 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353431() {
    super(1, p -> matchesRunLengths(p, false, true));
  }
}
