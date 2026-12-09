package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353402 Numbers k such that the k-th composition in standard order has its own run-lengths as a subsequence (not necessarily consecutive).
 * @author Gregory Morse
 */
public class A353402 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353402() {
    super(0, p -> matchesRunLengths(p, false, false));
  }
}
