package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335235 Numbers k such that the k-th composition in standard order (A066099) is pairwise coprime, where a singleton is always considered coprime.
 * @author Gregory Morse
 */
public class A335235 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335235() {
    super(1, p -> pairwiseCoprime(p, true));
  }
}
