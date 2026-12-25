package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335239 Numbers k such that the k-th composition in standard-order (A066099) does not have all pairwise coprime parts, where a singleton is not coprime unless it is (1).
 * @author Gregory Morse
 */
public class A335239 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335239() {
    super(1, p -> !pairwiseCoprime(p, false));
  }
}
