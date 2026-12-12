package irvine.oeis.a337;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A337696
 * @author Gregory Morse
 */
public class A337696 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A337696() {
    super(1, p -> CompositionParts.pairwiseNoncoprime(p, true));
  }
}
