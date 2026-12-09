package irvine.oeis.a333;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A333227 Numbers k such that the k-th composition in standard order is pairwise coprime, where a singleton is not coprime unless it is (1).
 * @author Gregory Morse
 */
public class A333227 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A333227() {
    super(1, p -> pairwiseCoprime(p, false));
  }
}
