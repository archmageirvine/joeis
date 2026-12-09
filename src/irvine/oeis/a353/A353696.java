package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353696 Numbers k such that the k-th composition in standard order (A066099) is empty, a singleton, or has run- lengths that are a consecutive subsequence that is already counted.
 * @author Gregory Morse
 */
public class A353696 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353696() {
    super(1, p -> matchesRunLengths(p, true, true));
  }
}
