package irvine.oeis.a353;

import irvine.oeis.CompositionRunFilter;

/**
 * A353852 Numbers k such that the k-th composition in standard order (row k of A066099) has all distinct run-sums.
 * @author Gregory Morse
 */
public class A353852 extends CompositionRunFilter {

  /** Construct the sequence. */
  public A353852() {
    super(0, p -> sameOrDistinct(p, true, false));
  }
}
