package irvine.oeis.a349;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A349051 Numbers k such that the k-th composition in standard order is an alternating permutation of {1..k} for some k.
 * @author Gregory Morse
 */
public class A349051 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A349051() {
    super(1, p -> isPermutation(p) && isAlternating(p, true));
  }
}
