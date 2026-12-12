package irvine.oeis.a337;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A337666
 * @author Gregory Morse
 */
public class A337666 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A337666() {
    super(1, p -> CompositionParts.pairwiseNoncoprime(p, false));
  }
}
