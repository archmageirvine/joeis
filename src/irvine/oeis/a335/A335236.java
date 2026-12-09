package irvine.oeis.a335;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A335236 Numbers k such that the k-th composition in standard order (A066099) is not a singleton nor pairwise coprime.
 * @author Gregory Morse
 */
public class A335236 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A335236() {
    super(1, p -> p.length != 1 && !pairwiseCoprime(p, true));
  }
}
