package irvine.oeis.a337;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A337696 Numbers k such that the k-th composition in standard order (A066099) is strict and pairwise non-coprime, meaning the parts are distinct and any two of them have a common divisor &gt; 1.
 * @author Gregory Morse
 */
public class A337696 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A337696() {
    super(1, p -> CompositionParts.pairwiseNoncoprime(p, true));
  }
}
