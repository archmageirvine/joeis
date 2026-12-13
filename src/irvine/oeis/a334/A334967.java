package irvine.oeis.a334;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A334967 Numbers k such that every subsequence (not necessarily contiguous) of the k-th composition in standard order (A066099) has a different sum.
 * @author Gregory Morse
 */
public class A334967 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A334967() {
    super(1, p -> CompositionParts.uniqueSubsequenceSums(p));
  }
}
