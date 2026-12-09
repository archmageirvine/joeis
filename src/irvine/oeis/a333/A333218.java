package irvine.oeis.a333;

import irvine.oeis.CompositionStatisticFilter;

/**
 * A333218 Numbers k such that the k-th composition in standard order is a permutation (of an initial interval).
 * @author Gregory Morse
 */
public class A333218 extends CompositionStatisticFilter {

  /** Construct the sequence. */
  public A333218() {
    super(1, p -> isPermutation(p));
  }
}
