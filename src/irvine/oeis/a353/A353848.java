package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353848 Numbers k such that the k-th composition in standard order (row k of A066099) has all equal run-sums.
 * @author Gregory Morse
 */
public class A353848 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353848() {
    super(0, p -> sameOrDistinct(p, true, true));
  }
}
