package irvine.oeis.a334;

import irvine.oeis.CompositionParts;
import irvine.oeis.CompositionRankFilter;

/**
 * A334967
 * @author Gregory Morse
 */
public class A334967 extends CompositionRankFilter {

  /** Construct the sequence. */
  public A334967() {
    super(1, p -> CompositionParts.uniqueSubsequenceSums(p));
  }
}
