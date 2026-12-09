package irvine.oeis.a350;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A350250 Numbers k such that the k-th composition in standard order is a non-alternating permutation of an initial interval of positive integers.
 * @author Gregory Morse
 */
public class A350250 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A350250() {
    super(1, p -> isPermutation(p) && !isAlternating(p, true));
  }
}
