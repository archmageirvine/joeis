package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353432 Numbers k such that the k-th composition in standard order has its own run-lengths as a consecutive subsequence.
 * @author Gregory Morse
 */
public class A353432 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353432() {
    super(1, p -> matchesRunLengths(p, true, false));
  }
}
